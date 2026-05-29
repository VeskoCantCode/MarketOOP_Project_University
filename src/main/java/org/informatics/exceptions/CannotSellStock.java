package org.informatics.exceptions;

public class CannotSellStock extends RuntimeException {
    private final String stockName;
    private final long requestedQuantity;
    private final long availableQuantity;
    private final long missingQuantity;

    public CannotSellStock(String stockName, long requestedQuantity, long availableQuantity) {
        super("Cannot sell " + stockName +
                ". Requested: " + requestedQuantity +
                ", Available: " + availableQuantity +
                ", Missing: " + (requestedQuantity - availableQuantity));
        this.stockName = stockName;
        this.requestedQuantity = requestedQuantity;
        this.availableQuantity = availableQuantity;
        this.missingQuantity = requestedQuantity - availableQuantity;
    }

}
