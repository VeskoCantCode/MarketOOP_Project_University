package org.informatics.service;

import org.informatics.data.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public interface ShopService {
    Receipt sellStock(Shop shop, Checkout checkout, Client client, ArrayList<SaleItem> items);
    void buyStock(Shop shop, Stock stock);
    void addCashier(Shop shop, Cashier cashier);
    void addCheckout(Shop shop, Checkout checkout);
    Receipt loadReceipt(long number);
    BigDecimal calculateWins(Shop shop);
    BigDecimal calculateExpenses(Shop shop);
    BigDecimal calculateTotalIncome(Shop shop);
    BigDecimal calculateSalaries(Shop shop);
}
