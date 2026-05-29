package org.informatics;

import org.informatics.data.EdibleStock;
import org.informatics.data.InedibleStock;
import org.informatics.data.Stock;
import org.informatics.exceptions.InvalidStockException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class StockTest {

    @Test
    void edibleMarkupIsApplied() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        // 5% markup on 1.20 -> 0.06 -> price 1.26
        assertEquals(new BigDecimal("1.26"), milk.getPrice());
    }

    @Test
    void inedibleMarkupIsApplied() {
        InedibleStock soap = new InedibleStock("Soap", new BigDecimal("2.00"), LocalDate.now().plusDays(30), 5);
        // 2.5% markup on 2.00 -> 0.05 -> price 2.05
        assertEquals(new BigDecimal("2.05"), soap.getPrice());
    }

    @Test
    void decreasePriceWhenNearExpiration() {
        // create edible stock whose expiration is within DAYS_BEFORE_EXPIRATION_DATE (5)
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(3), 10);
        // initial price 1.26
        BigDecimal decreased = milk.decreasePriceOfStockIfApproachingExpDate();
        // 10% discount of 1.26 => 0.126 -> rounded => 0.13 -> 1.26 - 0.13 = 1.13
        assertEquals(new BigDecimal("1.13"), decreased);
    }

    @Test
    void equalsByName() {
        Stock s1 = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 1);
        Stock s2 = new EdibleStock("Milk", new BigDecimal("1.50"), LocalDate.now().plusDays(20), 2);
        assertEquals(s1, s2);
    }


    @Test
    void stockIsExpiredReturnsFalseForFutureExpiration() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 5);
        assertFalse(milk.isExpired());
    }

    @Test
    void quantityCanBeDecreased() {
        EdibleStock milk = new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 10);
        milk.setQuantity(5);
        assertEquals(5, milk.getQuantity());
    }

    @Test
    void cannotCreateStockWithPastExpirationDate() {
        assertThrows(InvalidStockException.class, () -> 
            new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().minusDays(1), 5)
        );
    }

    @Test
    void cannotCreateStockWithEmptyName() {
        assertThrows(InvalidStockException.class, () ->
            new EdibleStock("", new BigDecimal("1.20"), LocalDate.now().plusDays(10), 5)
        );
    }

    @Test
    void cannotCreateStockWithNegativeQuantity() {
        assertThrows(InvalidStockException.class, () ->
            new EdibleStock("Milk", new BigDecimal("1.20"), LocalDate.now().plusDays(10), -1)
        );
    }

    @Test
    void cannotCreateStockWithNullName() {
        assertThrows(NullPointerException.class, () ->
                new EdibleStock(
                        null,
                        new BigDecimal("1.20"),
                        LocalDate.now().plusDays(10),
                        5
                )
        );
    }

    @Test
    void cannotCreateStockWithNegativePrice() {
        assertThrows(InvalidStockException.class, () ->
                new EdibleStock(
                        "Milk",
                        new BigDecimal("-1.20"),
                        LocalDate.now().plusDays(10),
                        5
                )
        );
    }
}

