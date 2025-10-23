package com.example.bank.repo;

import com.example.bank.domain.Account;
import java.util.List;
import java.util.Optional;

public class LoggingAccountRepository extends AccountRepositoryDecorator {

    public LoggingAccountRepository(AccountRepository inner) {
        super(inner);
    }

    @Override
    public void save(Account account) {
        System.out.println("save " + account.getId());
        super.save(account);
    }

    @Override
    public Optional<Account> findById(String id) {
        System.out.println("findById " + id);
        return super.findById(id);
    }

    @Override
    public List<Account> findAll() {
        System.out.println("findAll");
        return super.findAll();
    }

    @Override
    public void delete(String id) {
        System.out.println("delete " + id);
        super.delete(id);
    }
}
