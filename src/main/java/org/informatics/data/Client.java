package org.informatics.data;

import java.io.Serializable;
import java.math.BigDecimal;

public class Client implements Serializable {
    private String name;
    private BigDecimal balance;

    public Client(String name, BigDecimal balance){
        setName(name);
        setBalance(balance);
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Client name cannot be empty");
        }
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        if (balance == null) {
            throw new IllegalArgumentException("Balance cannot be null");
        }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Client balance cannot be negative");
        }
        this.balance = balance;
    }

    public void decreaseBalance(BigDecimal total) {
        if (total == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if (balance.compareTo(total) < 0) {
            throw new IllegalStateException("Insufficient client balance");
        }

        this.balance = this.balance.subtract(total);
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }

}

