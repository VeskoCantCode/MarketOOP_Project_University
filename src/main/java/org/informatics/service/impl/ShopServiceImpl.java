package org.informatics.service.impl;

import org.informatics.IO_Handling.ReceiptSerializer;
import org.informatics.data.*;
import org.informatics.exceptions.InsufficientFunds;
import org.informatics.exceptions.ReceiptPersistenceException;
import org.informatics.service.ReceiptService;
import org.informatics.service.ShopService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ShopServiceImpl implements ShopService {
    private long receiptCounter = 1;
    private final ReceiptService receiptService;

    public ShopServiceImpl(ReceiptService receiptService) {
        this.receiptService = receiptService;
    }

    public ShopServiceImpl() {
        this(new ReceiptServiceImpl());
    }

    private long generateReceiptNumber() {
        return receiptCounter++;
    }

    private BigDecimal calculateSaleUnitPrice(Stock stock) {
        BigDecimal unitPrice = stock.getPrice();
        if (stock.isNearExpiration()) {
            BigDecimal discount = unitPrice
                    .multiply(BigDecimal.valueOf(10))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            unitPrice = unitPrice.subtract(discount).setScale(2, RoundingMode.HALF_UP);
        }
        return unitPrice;
    }

    private BigDecimal calculateCurrentSalaries(Shop shop) {
        BigDecimal totalSalaries = BigDecimal.ZERO;
        for (Cashier cashier : shop.getCashiers()) {
            totalSalaries = totalSalaries.add(cashier.getSalary());
        }
        return totalSalaries;
    }

    @Override
    public void buyStock(Shop shop, Stock stock) {
        BigDecimal purchaseCost =
                stock.getPriceForDelivery()
                        .multiply(BigDecimal.valueOf(stock.getQuantity()));

        if (shop.getBalance().compareTo(purchaseCost) < 0) {
            throw new IllegalArgumentException("Not enough money!");
        }

        shop.getInventory().put(stock.getName(), stock);

        shop.setBalance(
                shop.getBalance().subtract(purchaseCost)
        );

        // TRACK TOTAL EXPENSES
        shop.setTotalSpentOnInventory(
                shop.getTotalSpentOnInventory().add(purchaseCost)
        );
    }


    @Override
    public Receipt sellStock(Shop shop, Checkout checkout, Client client, ArrayList<SaleItem> items) {
        if (checkout == null) {
            throw new IllegalArgumentException("Checkout cannot be null");
        }
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (!checkout.hasCashier()) {
            throw new IllegalStateException("Checkout has no cashier assigned");
        }

        checkout.enqueueClient(client);
        try {
            ArrayList<ReceiptItem> receiptItems = new ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;

            for (SaleItem item : items) {
                Stock stock = shop.getInventory().get(item.getStock().getName());

                if (stock == null) {
                    throw new IllegalArgumentException("Stock not available: " + item.getStock().getName());
                }

                long quantity = item.getQuantity();
                if (stock.getQuantity() < quantity) {
                    throw new IllegalArgumentException("Stock not available: " + stock.getName());
                }
                if (stock.isExpired()) {
                    continue;
                }

                BigDecimal unitPrice = calculateSaleUnitPrice(stock);

                total = total.add(unitPrice.multiply(BigDecimal.valueOf(quantity)));
                receiptItems.add(new ReceiptItem(stock.getName(), unitPrice, quantity));
            }

            if (receiptItems.isEmpty()) {
                throw new IllegalArgumentException("No valid items to sell.");
            }

            if (client.getBalance().compareTo(total) < 0) {
                BigDecimal missing = total.subtract(client.getBalance()).setScale(2, RoundingMode.HALF_UP);
                throw new InsufficientFunds("Client does not have enough money. Missing: " + missing);
            }

            for (SaleItem item : items) {
                Stock stock = shop.getInventory().get(item.getStock().getName());

                if (stock == null || stock.isExpired()) {
                    continue;
                }

                stock.setQuantity(stock.getQuantity() - item.getQuantity());
                if (stock.getQuantity() == 0) {
                    shop.getInventory().remove(stock.getName());
                }
            }

            client.decreaseBalance(total);

            Receipt receipt = new Receipt();
            receipt.setReceiptNumber(generateReceiptNumber());
            receipt.setCashier(checkout.getCashier());
            receipt.setClient(client);
            receipt.setDateTime(LocalDateTime.now());
            receipt.setItems(receiptItems);
            receipt.setTotalAmount(total);
            shop.getReceipts().add(receipt);

            receiptService.processReceipt(receipt);

            shop.setTotalRevenue(shop.getTotalRevenue().add(receipt.getTotalAmount()));
            shop.setBalance(shop.getBalance().add(receipt.getTotalAmount()));
            return receipt;
        } finally {
            checkout.removeClient(client);
        }
    }


    public void addCashier(Shop shop, Cashier cashier) {
        if (cashier == null) {
            throw new IllegalArgumentException("Cashier cannot be null");
        }
        shop.getCashiers().add(cashier);
    }


    public void addCheckout(Shop shop, Checkout checkout) {
        if (checkout == null) {
            throw new IllegalArgumentException("Cashier cannot be null");
        }
        shop.getCheckouts().add(checkout);
    }

    public Receipt loadReceipt(long receiptNumber) {
        ReceiptSerializer serializer = new ReceiptSerializer();
        try {
            return serializer.deserialize("receipt_" + receiptNumber + ".ser");
        } catch (ReceiptPersistenceException e) {
            throw new IllegalStateException("Could not load receipt #" + receiptNumber, e);
        }
    }

    public BigDecimal calculateExpenses(Shop shop) {
        return shop.getTotalSpentOnInventory();
    }

    public BigDecimal calculateWins(Shop shop) {
        return shop.getTotalRevenue()
                .subtract(calculateExpenses(shop));
    }

    public BigDecimal calculateTotalIncome(Shop shop) {
        return shop.getTotalRevenue();
    }

    public BigDecimal calculateSalaries(Shop shop) {
        BigDecimal totalSalaries = calculateCurrentSalaries(shop);
        shop.setTotalSalaries(totalSalaries);
        return totalSalaries;
    }

}
