package by.gornak.bankapp.repository;

import by.gornak.bankapp.exception.AccountNotFoundException;
import by.gornak.bankapp.model.Account;
import by.gornak.bankapp.util.FileUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FileAccountRepository implements AccountRepository {

    private final String filePath;
    private final List<Account> accounts;

    public FileAccountRepository(String filePath) {
        this.filePath = filePath;
        this.accounts = FileUtil.readAccounts(filePath);
    }

    @Override
    public void add(Account account) {
        accounts.add(account);
        FileUtil.writeAccounts(filePath, accounts);
    }

    @Override
    public void update(Account account) {
        findById(account.getId());
        FileUtil.writeAccounts(filePath, accounts);
    }

    @Override
    public void remove(int accountId) {
        accounts.remove(findById(accountId));
        FileUtil.writeAccounts(filePath, accounts);
    }

    @Override
    public Account findById(int id) {
        return accounts.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    @Override
    public List<Account> findByClientId(int clientId) {
        return accounts.stream()
                .filter(a -> a.getClientId() == clientId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> findAll() {
        return new ArrayList<>(accounts);
    }
}