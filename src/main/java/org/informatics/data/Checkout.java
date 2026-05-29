package org.informatics.data;
import java.util.LinkedList;
import java.util.Queue;

public class Checkout {
    private final int id;
    private Cashier cashier;


    public Checkout(int id) {
        this.id = id;
        this.clientQueue = new LinkedList<>();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Queue<Client> getClientQueue() {
        return clientQueue;
    }

    public void setClientQueue(Queue<Client> clientQueue) {
        this.clientQueue = clientQueue;
    }

    private Client client;
    private Queue<Client> clientQueue;

    public void assignCashier(Cashier cashier) {
        if (this.cashier != null) {
            throw new IllegalStateException("Checkout already has a cashier");
        }
        this.cashier = cashier;
    }

    public int getId() {
        return id;
    }

    public boolean hasCashier() {
        return cashier != null;
    }

    public void releaseCashier() {
        this.cashier = null;
    }

    public Cashier getCashier() {
        return cashier;
    }

    public void enqueueClient(Client client){
        if(client == null){
            throw new IllegalArgumentException("Client cannot be null");
        }
        clientQueue.add(client);
    }

    public void removeClient(Client client){
        if(client == null){
            throw new IllegalArgumentException("Client cannot be null");
        }
        clientQueue.remove(client);
    }

    @Override
    public String toString() {
        return "Checkout{" +
                "id=" + id +
                ", cashier=" + cashier +
                '}';
    }
}
