package by.gornak.bankapp.model;

import java.math.BigDecimal;

public class Account {

    private final int id;
    private final int clientId;
    private BigDecimal balance;

    public Account(int id, int clientId, BigDecimal balance) {
        this.id = id;
        this.clientId = clientId;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        balance = balance.subtract(amount);
    }
}