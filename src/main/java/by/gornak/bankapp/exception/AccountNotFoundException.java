package by.gornak.bankapp.exception;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(int id) {
        super("Счет с id " + id + " не найден");
    }
}