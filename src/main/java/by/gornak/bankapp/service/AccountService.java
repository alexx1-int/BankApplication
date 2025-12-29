package by.gornak.bankapp.service;

import by.gornak.bankapp.exception.*;
import by.gornak.bankapp.model.Account;
import by.gornak.bankapp.repository.AccountRepository;
import by.gornak.bankapp.repository.ClientRepository;

import java.math.BigDecimal;
import java.util.List;

public class AccountService {

    private static final BigDecimal COMMISSION = new BigDecimal("0.05");

    private final AccountRepository accountRepo;
    private final ClientRepository clientRepo;

    public AccountService(AccountRepository accountRepo, ClientRepository clientRepo) {
        this.accountRepo = accountRepo;
        this.clientRepo = clientRepo;
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidOperationException("Сумма должна быть положительной");
        }
    }

    public void openAccount(Account account) {
        clientRepo.findById(account.getClientId());

        try {
            accountRepo.findById(account.getId());
            throw new InvalidOperationException("Счет с таким ID уже существует");
        } catch (AccountNotFoundException ignored) {
        }

        accountRepo.add(account);
    }

    public void closeAccount(int accountId) {
        Account account = accountRepo.findById(accountId);

        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new InvalidOperationException("Счет не пуст");
        }

        accountRepo.remove(accountId);
    }

    public void deposit(int accountId, BigDecimal amount) {
        validateAmount(amount);
        Account account = accountRepo.findById(accountId);
        account.deposit(amount);
        accountRepo.update(account);
    }

    public void withdraw(int accountId, BigDecimal amount) {
        validateAmount(amount);
        Account account = accountRepo.findById(accountId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException();
        }

        account.withdraw(amount);
        accountRepo.update(account);
    }

    public void transfer(int fromId, int toId, BigDecimal amount) {
        if (fromId == toId) {
            throw new InvalidOperationException("Перевод на тот же счет запрещен");
        }

        validateAmount(amount);

        Account from = accountRepo.findById(fromId);
        Account to = accountRepo.findById(toId);

        BigDecimal total = amount.add(amount.multiply(COMMISSION));

        if (from.getBalance().compareTo(total) < 0) {
            throw new InsufficientFundsException();
        }

        from.withdraw(total);
        to.deposit(amount);

        accountRepo.update(from);
        accountRepo.update(to);
    }

    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }
}
