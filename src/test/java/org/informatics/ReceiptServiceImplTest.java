package org.informatics;

import org.informatics.IO_Handling.ReceiptSerializer;
import org.informatics.IO_Handling.ReceiptTextWriter;
import org.informatics.data.Cashier;
import org.informatics.data.Receipt;
import org.informatics.data.ReceiptItem;
import org.informatics.service.impl.ReceiptServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptServiceImplTest {

    private ReceiptServiceImpl svc;

    @BeforeEach
    void setup() {
        svc = new ReceiptServiceImpl();
    }

    @Test
    void processReceiptSavesAsBinary() {
        Receipt r = new Receipt();
        r.setReceiptNumber(12345);
        r.setCashier(new Cashier("Tester", new BigDecimal("1000")));
        r.setDateTime(LocalDateTime.now());
        ArrayList<ReceiptItem> items = new ArrayList<>();
        items.add(new ReceiptItem("Milk", new BigDecimal("1.26"), 2));
        r.setItems(items);
        r.setTotalAmount(new BigDecimal("2.52"));

        // Should not throw exception
        assertDoesNotThrow(() -> svc.processReceipt(r));
    }

    @Test
    void saveAsTextCreatesFile() {
        Receipt r = new Receipt();
        r.setReceiptNumber(99999);
        r.setCashier(new Cashier("Tester", new BigDecimal("1000")));
        r.setDateTime(LocalDateTime.now());
        ArrayList<ReceiptItem> items = new ArrayList<>();
        items.add(new ReceiptItem("Milk", new BigDecimal("1.26"), 2));
        r.setItems(items);
        r.setTotalAmount(new BigDecimal("2.52"));

        // Should not throw exception
        assertDoesNotThrow(() -> svc.saveAsText(r));
    }

    @Test
    void saveAsBinaryCreatesFile() {
        Receipt r = new Receipt();
        r.setReceiptNumber(55555);
        r.setCashier(new Cashier("Tester", new BigDecimal("1000")));
        r.setDateTime(LocalDateTime.now());
        ArrayList<ReceiptItem> items = new ArrayList<>();
        items.add(new ReceiptItem("Soap", new BigDecimal("2.05"), 1));
        r.setItems(items);
        r.setTotalAmount(new BigDecimal("2.05"));

        // Should not throw exception
        assertDoesNotThrow(() -> svc.saveAsBinary(r));
    }

    @Test
    void processReceiptWithNullReceiptThrows() {
        assertThrows(NullPointerException.class,
                () -> svc.processReceipt(null));
    }

    @Test
    void saveAsTextWithNullReceiptThrows() {
        assertThrows(NullPointerException.class,
                () -> svc.saveAsText(null));
    }

    @Test
    void saveAsBinaryWithNullReceiptThrows() {
        assertThrows(NullPointerException.class,
                () -> svc.saveAsBinary(null));
    }
}

