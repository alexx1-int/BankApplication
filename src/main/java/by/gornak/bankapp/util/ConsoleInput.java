package by.gornak.bankapp.util;

import by.gornak.bankapp.exception.InvalidOperationException;

import java.math.BigDecimal;
import java.util.Scanner;

public final class ConsoleInput {

    private static final Scanner scanner = new Scanner(System.in);

    private ConsoleInput() {
    }

    public static int readPositiveId(String message) {
        System.out.print(message);
        int id;

        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new InvalidOperationException("ID должен быть числом");
        }

        if (id < 0) {
            throw new InvalidOperationException("ID не может быть отрицательным");
        }

        return id;
    }

    public static BigDecimal readPositiveAmount(String message) {
        System.out.print(message);
        BigDecimal amount;

        try {
            amount = new BigDecimal(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new InvalidOperationException("Сумма должна быть числом");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidOperationException("Сумма должна быть больше 0");
        }

        return amount;
    }

    public static String readNonEmptyString(String message) {
        System.out.print(message);
        String value = scanner.nextLine();

        if (value == null || value.isBlank()) {
            throw new InvalidOperationException("Поле не может быть пустым");
        }

        return value;
    }

    public static String readPhone(String message) {
        System.out.print(message);
        String phone = scanner.nextLine();

        if (!phone.matches("\\+\\d{10,12}")) {
            throw new InvalidOperationException("Телефон должен содержать 10–11 цифр");
        }

        return phone;
    }
}