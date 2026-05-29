package org.informatics;

import org.informatics.data.*;
import org.informatics.service.ShopService;
import org.informatics.service.impl.ShopServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shop shop1 = new Shop("Evropa", BigDecimal.valueOf(1000));
        ShopService shopService1 = new ShopServiceImpl();

        EdibleStock milk1 = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        InedibleStock soap1 = new InedibleStock("Soap", new BigDecimal("2.00"), LocalDate.now().plusDays(30), 5);

        ArrayList<SaleItem> basket1 = new ArrayList<>();
        basket1.add(new SaleItem(milk1, 10));
        basket1.add(new SaleItem(soap1, 5));

        Cashier cashier1 = new Cashier("John Doe", new BigDecimal("1500.00"));
        Checkout checkout1 = new Checkout(1);

        Client client1 = new Client("Allan",  new BigDecimal("200.00"));

        shopService1.addCashier(shop1, cashier1);
        shopService1.addCheckout(shop1, checkout1);
        checkout1.assignCashier(cashier1);

        try {
            //TESTING THE SYSTEM
            //test 1: INITIAL SHOP STATE
            System.out.println("=== TEST 1: Initial Shop State ===");
            System.out.println("Shop: " + shop1.getName());
            System.out.println("Initial Balance: $" + shop1.getBalance());
            System.out.println();

            // Test 2: Stock Details Before Purchase
            System.out.println("=== TEST 2: Stock Details ===");
            System.out.println("Stock 1 - " + milk1.getName() +
                    " | Delivery Price: $" + milk1.getPriceForDelivery() +
                    " | Sale Price: $" + milk1.getPrice() +
                    " | Quantity: " + milk1.getQuantity() +
                    " | Exp Date: " + milk1.getExpirationDate());
            System.out.println("Stock 2 - " + soap1.getName() +
                    " | Delivery Price: $" + soap1.getPriceForDelivery() +
                    " | Sale Price: $" + soap1.getPrice() +
                    " | Quantity: " + soap1.getQuantity() +
                    " | Exp Date: " + soap1.getExpirationDate());
            System.out.println();

            // Test 3: Buying Stock
            System.out.println("=== TEST 3: Buying Stock ===");
            shopService1.buyStock(shop1, milk1);
            System.out.println("✓ Bought: " + milk1.getName() + " | Cost: $" + milk1.getPriceForDelivery());
            shopService1.buyStock(shop1, soap1);
            System.out.println("✓ Bought: " + soap1.getName() + " | Cost: $" + soap1.getPriceForDelivery());
            System.out.println("Inventory Count: " + shop1.getInventory().size());
            System.out.println();

            // Test 4: Balance After Buying
            System.out.println("=== TEST 4: Balance After Buying ===");
            System.out.println("Shop Balance After Purchases: $" + shop1.getBalance());
            System.out.println();

            // Test 5: Cashier and Checkout Info
            System.out.println("=== TEST 5: Cashier & Checkout Info ===");
            System.out.println("Cashier: " + checkout1.getCashier());
            System.out.println();

            // Test 6: Basket Contents
            System.out.println("=== TEST 6: Basket Contents ===");
            for (SaleItem item : basket1) {
                System.out.println("- " + item.getStock().getName() +
                        " | Quantity: " + item.getQuantity() +
                        " | Unit Price: $" + item.getStock().getPrice());
            }
            System.out.println();

            // Test 7: Selling Stock
            System.out.println("=== TEST 7: Selling Stock ===");
            Receipt receipt = shopService1.sellStock(shop1, checkout1, client1, basket1);
            System.out.println("✓ Sale Completed");
            System.out.println("Receipt Number: " + receipt.getReceiptNumber());
            System.out.println("Receipt Total: $" + receipt.getTotalAmount());
            System.out.println();

            // Test 8: Inventory After Sale
            System.out.println("=== TEST 8: Inventory After Sale ===");
            System.out.println("Remaining Inventory Count: " + shop1.getInventory().size());
            System.out.println("Milk Quantity: " + milk1.getQuantity());
            System.out.println("Soap Quantity: " + soap1.getQuantity());
            System.out.println();

            // Test 9: Final Balance
            System.out.println("=== TEST 9: Final Balance ===");
            System.out.println("Shop Balance After Sale: $" + shop1.getBalance());
            System.out.println();

            // Test 10: Receipts List
            System.out.println("=== TEST 10: Shop Receipts ===");
            System.out.println("Total Receipts: " + shop1.getReceipts().size());
            for (Receipt r : shop1.getReceipts()) {
                System.out.println("Receipt #" + r.getReceiptNumber() + " | Total: $" + r.getTotalAmount());
            }
            System.out.println("_-________-____");

            //DESERIALIZATION
            Receipt loadedReceipt = shopService1.loadReceipt(1);
            System.out.println(loadedReceipt);


            //CALCULATE EXPENSES + WINS
            BigDecimal profit = shopService1.calculateWins(shop1);
            BigDecimal totalIncome = shopService1.calculateTotalIncome(shop1);
            BigDecimal totalExpenses = shopService1.calculateExpenses(shop1);
            BigDecimal totalSalaries = shopService1.calculateSalaries(shop1);
            System.out.println("Total Income: " + totalIncome);
            System.out.println("Total Expenses: " + totalExpenses);
            System.out.println("Profit/Wins: " + profit);
            System.out.println("Total Salaries: " + totalSalaries);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }


    }
}
