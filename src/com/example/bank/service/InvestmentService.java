package com.example.bank.service;

import com.example.bank.domain.Account;
import java.math.BigDecimal;

public class InvestmentService {
    public void investPercent(Account account, BigDecimal percent){
        if(!account.supportsInvestments()){
            throw new UnsupportedOperationException("Account does not support investing");
        }
        account.invest(percent);
    }
}
