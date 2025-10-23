package com.example.bank.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends BaseAccount {

    public SavingsAccount(String id, String owner, BigDecimal initial) {
        super(id, owner, initial);
    }

    @Override
    public boolean supportsInvestments() {
        return true;
    }

    @Override
    public void invest(BigDecimal percent) {
        requirePositive(percent);
        if (percent.compareTo(BigDecimal.valueOf(100)) > 0)
            throw new IllegalArgumentException("percent must be <= 100");

        BigDecimal gain = balance
                .multiply(percent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        balance = balance.add(gain).setScale(2, RoundingMode.HALF_UP);
    }
}
