package by.gornak.bankapp.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(int id) {
        super("Клиент с id " + id + " не найден");
    }
}