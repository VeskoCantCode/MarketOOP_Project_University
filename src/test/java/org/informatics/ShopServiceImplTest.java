package org.informatics;

import org.informatics.data.*;
import org.informatics.exceptions.InsufficientFunds;
import org.informatics.service.impl.ShopServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ShopServiceImplTest {

    private Shop shop;
    private ShopServiceImpl service;
    private Cashier cashier;
    private Checkout checkout;
    private Client client;

    @BeforeEach
    void setup() {
        shop = new Shop("TestShop", new BigDecimal("1000.00"));
        service = new ShopServiceImpl();
        cashier = new Cashier("John", new BigDecimal("1500"));
        checkout = new Checkout(1);
        checkout.assignCashier(cashier);
        client = new Client("Anna", new BigDecimal("20.00"));
    }

    @Test
    void buyStockReducesBalanceAndTracksExpenses() {
        Stock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        service.buyStock(shop, milk);

        // purchase cost = 1.20 * 10 = 12.00
        assertEquals(new BigDecimal("988.00"), shop.getBalance());
        assertEquals(new BigDecimal("12.00"), shop.getTotalSpentOnInventory());
        assertTrue(shop.getInventory().containsKey("Milk"));
    }

    @Test
    void buyStockThrowsWhenInsufficientFunds() {
        Shop poor = new Shop("Poor", new BigDecimal("1.00"));
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        assertThrows(IllegalArgumentException.class, () -> service.buyStock(poor, milk));
    }

    @Test
    void sellStockCreatesReceipt() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        InedibleStock soap = new InedibleStock("Soap", new BigDecimal("2.00"), LocalDate.now().plusDays(30), 5);

        service.buyStock(shop, milk);  // -12.00
        service.buyStock(shop, soap);  // -10.00 -> balance 978.00

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));
        basket.add(new SaleItem(soap, 3));

        Receipt receipt = service.sellStock(shop, checkout, client, basket);

        // Verify receipt was created and added to shop
        assertNotNull(receipt);
        assertEquals(1, shop.getReceipts().size());
        assertTrue(shop.getReceipts().contains(receipt));
    }

    @Test
    void sellNonExistingStockThrows() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2)); // milk not bought into shop -> should fail

        assertThrows(IllegalArgumentException.class, () -> service.sellStock(shop, checkout, client, basket));
    }

    @Test
    void sellStockReducesQuantity() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        service.buyStock(shop, milk);

        assertEquals(10, milk.getQuantity());

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 3));

        service.sellStock(shop, checkout, client, basket);

        assertEquals(7, milk.getQuantity());
    }

    @Test
    void sellStockCalculatesCorrectTotal() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        InedibleStock soap = new InedibleStock("Soap", new BigDecimal("2.00"), LocalDate.now().plusDays(30), 5);

        service.buyStock(shop, milk);
        service.buyStock(shop, soap);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));  // 1.26 * 2 = 2.52
        basket.add(new SaleItem(soap, 3));  // 2.05 * 3 = 6.15

        Receipt receipt = service.sellStock(shop, checkout, client, basket);

        // Total should be 2.52 + 6.15 = 8.67
        assertEquals(new BigDecimal("8.67"), receipt.getTotalAmount());
        assertEquals(new BigDecimal("1.26"), milk.getPrice());
        assertEquals(new BigDecimal("2.05"), soap.getPrice());
    }

    @Test
    void cannotSellMoreThanAvailableQuantity() {
        EdibleStock milk = new EdibleStock(
                "Milk",
                new BigDecimal("1.20"),
                LocalDate.now().plusDays(10),
                5
        );

        service.buyStock(shop, milk);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 10)); // trying to sell more than available

        assertThrows(IllegalArgumentException.class,
                () -> service.sellStock(shop, checkout, client, basket));
    }

    @Test
    void cannotSellEmptyBasket() {
        ArrayList<SaleItem> basket = new ArrayList<>();

        assertThrows(IllegalArgumentException.class,
                () -> service.sellStock(shop, checkout, client, basket));
    }


    @Test
    void cannotSellWithNullCheckout() {
        EdibleStock milk = new EdibleStock(
                "Milk",
                new BigDecimal("1.20"),
                LocalDate.now().plusDays(10),
                10
        );

        service.buyStock(shop, milk);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));

        assertThrows(IllegalArgumentException.class,
                () -> service.sellStock(shop, null, client, basket));
    }

    @Test
    void cannotSellWithNullClient() {
        EdibleStock milk = new EdibleStock(
                "Milk",
                new BigDecimal("1.20"),
                LocalDate.now().plusDays(10),
                10
        );

        service.buyStock(shop, milk);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));

        assertThrows(IllegalArgumentException.class,
                () -> service.sellStock(shop, checkout, null, basket));
    }

    @Test
    void cannotSellNullBasket() {
        assertThrows(NullPointerException.class,
                () -> service.sellStock(shop, checkout, client, null));
    }

    @Test
    void stockQuantityBecomesZeroAfterSellingAllItems() {
        EdibleStock milk = new EdibleStock(
                "Milk",
                new BigDecimal("1.20"),
                LocalDate.now().plusDays(10),
                5
        );

        service.buyStock(shop, milk);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 5));

        service.sellStock(shop, checkout, client, basket);

        assertEquals(0, milk.getQuantity());
    }

    @Test
    void checkoutSaleDeductsClientBalanceAndReturnsChange() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        InedibleStock soap = new InedibleStock("Soap", new BigDecimal("2.00"), LocalDate.now().plusDays(30), 5);

        service.buyStock(shop, milk);
        service.buyStock(shop, soap);

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));
        basket.add(new SaleItem(soap, 3));

        Receipt receipt = service.sellStock(shop, checkout, client, basket);

        assertNotNull(receipt);
        assertEquals(new BigDecimal("8.67"), receipt.getTotalAmount());
        assertNotNull(receipt.getClient());
        assertEquals(new BigDecimal("11.33"), client.getBalance());
        assertEquals(cashier, receipt.getCashier());
        assertEquals(new BigDecimal("8.67"), shop.getTotalRevenue());
        assertEquals(new BigDecimal("986.67"), shop.getBalance());
        assertEquals(new BigDecimal("1.26"), milk.getPrice());
        assertEquals(new BigDecimal("2.05"), soap.getPrice());
    }

    @Test
    void checkoutSaleThrowsWhenClientHasInsufficientFunds() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        service.buyStock(shop, milk);

        Client poorClient = new Client("Anna", new BigDecimal("1.00"));

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));

        assertThrows(InsufficientFunds.class,
                () -> service.sellStock(shop, checkout, poorClient, basket));
        assertEquals(new BigDecimal("1.00"), poorClient.getBalance());
    }

    @Test
    void checkoutSaleThrowsWhenCheckoutHasNoCashier() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        service.buyStock(shop, milk);

        Checkout checkout = new Checkout(1);
        Client client = new Client("Anna", new BigDecimal("20.00"));

        ArrayList<SaleItem> basket = new ArrayList<>();
        basket.add(new SaleItem(milk, 2));

        assertThrows(IllegalStateException.class,
                () -> service.sellStock(shop, checkout, client, basket));
    }

    @Test
    void loadReceiptThrowsWhenReceiptFileIsMissing() {
        assertThrows(IllegalStateException.class, () -> service.loadReceipt(999999));
    }

    @Test
    void calculateExpensesAndSalariesDoNotDoubleCount() {
        shop.getCashiers().add(new Cashier("Alice", new BigDecimal("1000.00")));
        shop.getCashiers().add(new Cashier("Bob", new BigDecimal("500.00")));

        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        service.buyStock(shop, milk);

        assertEquals(new BigDecimal("1500.00"), service.calculateSalaries(shop));
        assertEquals(new BigDecimal("12.00"), service.calculateExpenses(shop));
        assertEquals(new BigDecimal("12.00"), service.calculateExpenses(shop));
        assertEquals(new BigDecimal("1500.00"), shop.getTotalSalaries());
    }
}

