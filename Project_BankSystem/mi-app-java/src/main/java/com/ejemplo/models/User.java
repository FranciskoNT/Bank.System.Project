package com.ejemplo.models;

import java.math.BigDecimal; //For monetary values, BigDecimal is preferred over float or double to avoid precision issues.

public class User {

    private final int id;
    private final String name;
    private final String email;
    private final String phone;
    private final String accountNumber; // null in administrators
    private final BigDecimal balance;   // null in administrators

    public User(int id, String name, String email, String phone,
                String accountNumber, BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
