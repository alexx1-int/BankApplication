package by.gornak.bankapp.repository;

import by.gornak.bankapp.model.Account;

import java.util.List;

public interface AccountRepository {

    void add(Account account);

    void update(Account account);

    void remove(int accountId);

    Account findById(int id);

    List<Account> findByClientId(int clientId);

    List<Account> findAll();
}