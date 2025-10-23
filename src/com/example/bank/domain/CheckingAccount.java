package com.example.bank.domain;

import java.math.BigDecimal;

public class CheckingAccount extends BaseAccount {

    public CheckingAccount(String id, String owner, BigDecimal initial) {
        super(id, owner, initial);
    }

    @Override
    public boolean supportsInvestments() {
        return false;
    }
}
