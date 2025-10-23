package com.example.bank.facade;

import com.example.bank.domain.*;
import com.example.bank.repo.AccountRepository;
import com.example.bank.service.InvestmentService;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class BankingFacade {

    private final AccountRepository repo;
    private final InvestmentService investmentService;

    public BankingFacade(AccountRepository repo, InvestmentService investmentService) {
        this.repo = repo;
        this.investmentService = investmentService;
    }

    public void createAccount(String id, String owner, String type, BigDecimal initial) {
        Account acc;
        switch (type.toLowerCase()) {
            case "checking":
                acc = new CheckingAccount(id, owner, initial);
                break;
            case "savings":
                acc = new SavingsAccount(id, owner, initial);
                break;
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }
        repo.save(acc);
    }

    public void deposit(String id, BigDecimal amount) {
        Account a = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found: " + id));
        a.deposit(amount);
        repo.save(a);
    }

    public void withdraw(String id, BigDecimal amount) {
        Account a = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found: " + id));
        a.withdraw(amount);
        repo.save(a);
    }

    public void transfer(String fromId, String toId, BigDecimal amount) {
        if (fromId.equals(toId))
            throw new IllegalArgumentException("from == to");
        Account from = repo.findById(fromId).orElseThrow(() -> new IllegalArgumentException("Not found: " + fromId));
        Account to = repo.findById(toId).orElseThrow(() -> new IllegalArgumentException("Not found: " + toId));
        from.withdraw(amount);
        to.deposit(amount);
        repo.save(from);
        repo.save(to);
    }

    public void investWithSafetyMode(String id, BigDecimal percent) {
        Account a = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found: " + id));
        investmentService.investPercent(a, percent);
        repo.save(a);
    }

    public String report() {
        List<Account> all = repo.findAll();
        return all.stream()
                .map(a -> a.getId() + " | " + a.getOwner() + " | " + a.getClass().getSimpleName() + " | balance="
                        + a.getBalance())
                .collect(Collectors.joining("\n"));
    }
}
