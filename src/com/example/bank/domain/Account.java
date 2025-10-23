package com.example.bank.domain;

import java.math.BigDecimal;

public interface Account {
    String getId();

    String getOwner();

    BigDecimal getBalance();

    void deposit(BigDecimal amount);

    void withdraw(BigDecimal amount);

    boolean supportsInvestments();

    void invest(BigDecimal percent);
}
