package org.informatics.data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Receipt implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private long receiptNumber;
    private Client client;
    private Cashier cashier;
    private LocalDateTime dateTime;
    private ArrayList<ReceiptItem> items;
    private BigDecimal totalAmount;

    public Receipt(){
        this.items = new ArrayList<>();
    }

    public void setReceiptNumber(long receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public Cashier getCashier() {
        return cashier;
    }

    public void setCashier(Cashier cashier) {
        this.cashier = cashier;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public ArrayList<ReceiptItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<ReceiptItem> items) {
        this.items = items;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    public long getReceiptNumber() {
        return receiptNumber;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Receipt #").append(receiptNumber).append("\n");
        sb.append("Cashier: ").append(cashier == null ? "N/A" : cashier).append("\n");
        if (client != null) {
            sb.append("Client: ").append(client).append("\n");
        }
        sb.append("Date: ").append(dateTime).append("\n");
        sb.append("Items:\n");

        for (ReceiptItem item : items) {
            sb.append("- ").append(item).append("\n");
        }

        sb.append("Total: ").append(totalAmount);

        return sb.toString();
    }
}
