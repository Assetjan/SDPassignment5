package com.example.bank.repo;

import com.example.bank.domain.Account;
import java.util.List;
import java.util.Optional;

public abstract class AccountRepositoryDecorator implements AccountRepository {
    protected final AccountRepository inner;

    protected AccountRepositoryDecorator(AccountRepository inner) {
        this.inner = inner;
    }

    @Override
    public void save(Account account) {
        inner.save(account);
    }

    @Override
    public Optional<Account> findById(String id) {
        return inner.findById(id);
    }

    @Override
    public List<Account> findAll() {
        return inner.findAll();
    }

    @Override
    public void delete(String id) {
        inner.delete(id);
    }
}
