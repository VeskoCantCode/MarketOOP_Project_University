package org.informatics.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EdibleStock extends Stock{
    private static final BigDecimal MARKUP_PERCENT = BigDecimal.valueOf(5.0);
    public EdibleStock(String name, BigDecimal priceForDelivery, LocalDate expirationDate, int quantity) {
        super(name, priceForDelivery, expirationDate, quantity);
    }

    @Override
    protected BigDecimal getMarkupPercent(){
        return MARKUP_PERCENT;
    }

}
