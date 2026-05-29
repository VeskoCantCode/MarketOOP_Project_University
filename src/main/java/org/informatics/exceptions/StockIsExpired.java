package org.informatics.exceptions;

public class StockIsExpired extends RuntimeException {
    public StockIsExpired(String message) {
        super(message);
    }
}
