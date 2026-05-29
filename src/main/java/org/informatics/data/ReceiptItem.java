package org.informatics.data;

import java.io.Serializable;
import java.math.BigDecimal;

public class ReceiptItem implements Serializable {
    private String productName;
    private BigDecimal unitPrice;
    private long quantity;

    public ReceiptItem(String productName, BigDecimal unitPrice, long quantity) {
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return productName + " | " + unitPrice + "$x" + quantity;
    }
}
