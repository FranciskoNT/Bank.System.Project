package com.ejemplo.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//A line of history of a bank account, representing a single transaction or movement.
public class Movement {

    private final String type;
    private final String otherAccount;
    private final BigDecimal amount;
    private final LocalDateTime date;

    public Movement(String type, String otherAccount, BigDecimal amount, LocalDateTime date) {
        this.type = type;
        this.otherAccount = otherAccount;
        this.amount = amount;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public String getOtherAccount() {
        return otherAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
