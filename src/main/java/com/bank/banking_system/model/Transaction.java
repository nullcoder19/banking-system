package com.bank.banking_system.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private String type; // CREDIT / DEBIT
    private LocalDateTime date;

    @ManyToOne
    private Account account;

    public Transaction() {}

    public Transaction(double amount, String type, Account account) {
        this.amount = amount;
        this.type = type;
        this.account = account;
        this.date = LocalDateTime.now();
    }

    // getters
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public LocalDateTime getDate() { return date; }
}
