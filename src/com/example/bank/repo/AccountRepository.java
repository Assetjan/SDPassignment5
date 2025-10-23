package com.example.bank.repo;

import com.example.bank.domain.Account;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    void save(Account account);
    Optional<Account> findById(String id);
    List<Account> findAll();
    void delete(String id);
}
