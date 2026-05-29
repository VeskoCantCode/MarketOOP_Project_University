package org.informatics.data;

import org.informatics.exceptions.InvalidStockException;

public class SaleItem {
    private Stock stock;
    private long quantity;

    public SaleItem(Stock stock, long quantity) {
        setQuantity(quantity);
        setStock(stock);
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }
}
