package org.informatics.data;

import org.informatics.exceptions.CannotSellStock;
import org.informatics.exceptions.InvalidStockException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.UUID;
import java.time.temporal.ChronoUnit;

public abstract class Stock {
    private final int DAYS_BEFORE_EXPIRATION_DATE = 5;
    private final double PERCENT_FOR_PRODUCT_CLOSE_TO_EXP_DATE = 10.0;

    private final String id = "PRD_" + UUID.randomUUID().toString();
    private  String name;
    private BigDecimal priceForDelivery;
    private BigDecimal price;
    private LocalDate expirationDate;
    private long quantity;



    public Stock(String name, BigDecimal priceForDelivery, LocalDate expirationDate, long quantity) {
        setName(name);
        setPriceForDelivery(priceForDelivery);
        setExpirationDate(expirationDate);
        setQuantity(quantity);
        recalculatePrice();

    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isEmpty()){
            throw new InvalidStockException("Stock name cannot be empty");
        }
        else if(name.length() > 50){
            throw new InvalidStockException("Stock name cannot be longer than 50 characters");
        }
        this.name = name;
    }

    public BigDecimal getPriceForDelivery() {
        return priceForDelivery;
    }

    public void setPriceForDelivery(BigDecimal priceForDelivery) {
        if (priceForDelivery.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidStockException("priceForDelivery must be positive");
        }
        this.priceForDelivery = priceForDelivery;
        recalculatePrice();
    }


    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        if(expirationDate != null && expirationDate.isBefore(LocalDate.now())){
            throw new InvalidStockException("Expiration date cannot be in the past");
        }
        this.expirationDate = expirationDate;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        if(quantity < 0){
            throw new InvalidStockException("Quantity of stock must be positive");
        }
        this.quantity = quantity;
    }

    protected abstract BigDecimal getMarkupPercent();

    public void recalculatePrice(){
        BigDecimal percent = getMarkupPercent();
        BigDecimal markup = priceForDelivery
                .multiply(percent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        this.price = priceForDelivery.add(markup).setScale(2, RoundingMode.HALF_UP);
    }

    public boolean isExpired(){
        if (expirationDate == null) {
            return false;
        }
        return LocalDate.now().isAfter(expirationDate);
    }

    public boolean isNearExpiration(){
        if (expirationDate == null) {
            return false;
        }

        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
        return daysLeft <= DAYS_BEFORE_EXPIRATION_DATE;
    }

    public BigDecimal decreasePriceOfStockIfApproachingExpDate(){
        if(isNearExpiration()){
            BigDecimal discount = price.multiply(BigDecimal.valueOf(PERCENT_FOR_PRODUCT_CLOSE_TO_EXP_DATE))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            this.price = price.subtract(discount).setScale(2, RoundingMode.HALF_UP);
        }
        return this.price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stock stock)) return false;

        return name.equals(stock.name);
    }

    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Stock{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", priceForDelivery=" + priceForDelivery +
                ", price=" + price +
                ", expirationDate=" + expirationDate +
                ", quantity=" + quantity +
                '}';
    }
}
