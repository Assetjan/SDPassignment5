package com.example.bank.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class BaseAccount implements Account {
    protected final String id;
    protected final String owner;
    protected BigDecimal balance;

    protected BaseAccount(String id, String owner, BigDecimal initial) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        if (owner == null || owner.isBlank()) throw new IllegalArgumentException("owner required");
        if (initial == null || initial.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("initial >= 0");
        this.id = id;
        this.owner = owner;
        this.balance = initial.setScale(2, RoundingMode.HALF_UP);
    }

    @Override public String getId() { return id; }
    @Override public String getOwner() { return owner; }
    @Override public BigDecimal getBalance() { return balance; }

    @Override public void deposit(BigDecimal amount) {
        requirePositive(amount);
        balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
    }

    @Override public void withdraw(BigDecimal amount) {
        requirePositive(amount);
        if (balance.compareTo(amount) < 0) throw new IllegalStateException("Insufficient funds");
        balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
    }

    protected void requirePositive(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("amount > 0");
    }

    @Override public void invest(BigDecimal percent) {
        throw new UnsupportedOperationException(getClass().getSimpleName() + " does not support investing");
    }
}
