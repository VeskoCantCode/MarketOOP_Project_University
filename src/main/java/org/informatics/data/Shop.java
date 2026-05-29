package org.informatics.data;

import org.informatics.exceptions.InvalidShopName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Shop {
    private BigDecimal balance;
    private BigDecimal totalSpentOnInventory = BigDecimal.ZERO;
    private BigDecimal totalRevenue = BigDecimal.ZERO;
    private BigDecimal totalSalaries = BigDecimal.ZERO;


    private String name;
    private Map<String, Stock> inventory; //delivered stocks
    private ArrayList<Cashier> cashiers;
    private ArrayList<Receipt> receipts; //sold stocks
    private ArrayList<Checkout> checkouts;

    public Shop(String name, BigDecimal initialBalance){
        setName(name);
        setBalance(initialBalance);
        this.inventory = new HashMap<>();
        this.cashiers = new ArrayList<>();
        this.receipts = new ArrayList<>();
        this.checkouts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isEmpty()) throw new InvalidShopName("Name cannot be empty");
        if(name.length() > 50) throw new InvalidShopName("Name cannot be longer than 50 characters");
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        if(balance.compareTo(BigDecimal.ZERO) < 0){
            this.balance = BigDecimal.ZERO;
            throw new InvalidShopName("Balance cannot be negative. Setting balance to 0");
        }
        this.balance = balance;
    }

    public Map<String, Stock> getInventory() {
        return inventory;
    }

    public void setInventory(HashMap<String, Stock> inventory) {
        this.inventory = inventory;
    }

    public ArrayList<Cashier> getCashiers() {
        return cashiers;
    }

    public void setCashiers(ArrayList<Cashier> cashiers) {
        this.cashiers = cashiers;
    }

    public BigDecimal getTotalSalaries() {
        return totalSalaries;
    }

    public void setTotalSalaries(BigDecimal totalSalaries) {
        this.totalSalaries = totalSalaries;
    }

    public void setInventory(Map<String, Stock> inventory) {
        this.inventory = inventory;
    }

    public ArrayList<Receipt> getReceipts() {
        return receipts;
    }

    public void setReceipts(ArrayList<Receipt> receipts) {
        this.receipts = receipts;
    }

    public ArrayList<Checkout> getCheckouts() {
        return checkouts;
    }

    public void setCheckouts(ArrayList<Checkout> checkouts) {
        this.checkouts = checkouts;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    @Override
    public String toString() {
        return "Shop{" +
                "balance=" + balance +
                ", totalSpentOnInventory=" + totalSpentOnInventory +
                ", totalRevenue=" + totalRevenue +
                ", totalSalaries=" + totalSalaries +
                ", name='" + name + '\'' +
                ", inventory=" + inventory +
                ", cashiers=" + cashiers +
                ", receipts=" + receipts +
                ", checkouts=" + checkouts +
                '}';
    }

    public BigDecimal getTotalSpentOnInventory() {
        return totalSpentOnInventory;
    }

    public void setTotalSpentOnInventory(BigDecimal totalSpentOnInventory) {
        this.totalSpentOnInventory = totalSpentOnInventory;
    }
}
