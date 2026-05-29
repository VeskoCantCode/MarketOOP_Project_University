package org.informatics.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InedibleStock extends Stock{
    private static final BigDecimal MARKUP_PERCENT = BigDecimal.valueOf(2.5);
    public InedibleStock(String name, BigDecimal priceForDelivery, LocalDate expirationDate, int quantity) {
        super(name, priceForDelivery, expirationDate, quantity);
    }
    @Override
    protected BigDecimal getMarkupPercent(){
        return MARKUP_PERCENT;
    }
}
