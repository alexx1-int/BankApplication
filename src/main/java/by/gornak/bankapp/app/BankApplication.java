package by.gornak.bankapp.app;

import by.gornak.bankapp.exception.*;
import by.gornak.bankapp.model.Account;
import by.gornak.bankapp.model.Client;
import by.gornak.bankapp.repository.*;
import by.gornak.bankapp.service.AccountService;
import by.gornak.bankapp.service.ClientService;
import by.gornak.bankapp.util.ConsoleInput;

import java.math.BigDecimal;

public class BankApplication {

    public static void main(String[] args) {

        ClientRepository clientRepo =
                new FileClientRepository("clients.txt");

        AccountRepository accountRepo =
                new FileAccountRepository("accounts.txt");

        ClientService clientService =
                new ClientService(clientRepo, accountRepo);

        AccountService accountService =
                new AccountService(accountRepo, clientRepo);

        while (true) {
            try {
                printMenu();
                int choice = ConsoleInput.readPositiveId("Ввод: ");

                switch (choice) {
                    case 1 -> addClient(clientService);
                    case 2 -> updateClient(clientService);
                    case 3 -> removeClient(clientService);
                    case 4 -> openAccount(accountService);
                    case 5 -> closeAccount(accountService);
                    case 6 -> deposit(accountService);
                    case 7 -> withdraw(accountService);
                    case 8 -> transfer(accountService);
                    case 9 -> search(clientService);
                    case 10 -> showAllClients(clientService, accountService);
                    case 11 -> showAllAccounts(accountService, clientService);
                    case 0 -> System.exit(0);
                    default -> System.out.println("Неверный пункт");
                }

            } catch (InvalidOperationException |
                     InsufficientFundsException |
                     ClientNotFoundException |
                     AccountNotFoundException e) {

                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("""
                1. Добавить клиента
                2. Изменить клиента
                3. Удалить клиента
                4. Открыть счет
                5. Закрыть счет
                6. Пополнить счёт
                7. Снять средства
                8. Перевод средств
                9. Поиск по фамилии
                10. Показать всех клиентов
                11. Показать все счета
                0. Выход
                """);
    }

    private static void addClient(ClientService s) {
        int id = ConsoleInput.readPositiveId("ID клиента: ");
        String lastName = ConsoleInput.readNonEmptyString("Фамилия: ");
        String phone = ConsoleInput.readPhone("Телефон: ");
        s.addClient(new Client(id, lastName, phone));
        System.out.println("Клиент добавлен!");
    }

    private static void updateClient(ClientService s) {
        int id = ConsoleInput.readPositiveId("ID клиента: ");
        String lastName = ConsoleInput.readNonEmptyString("Фамилия: ");
        String phone = ConsoleInput.readPhone("Телефон: ");
        s.updateClient(new Client(id, lastName, phone));
    }

    private static void removeClient(ClientService s) {
        s.removeClient(ConsoleInput.readPositiveId("ID клиента: "));
    }

    private static void search(ClientService s) {
        String lastName = ConsoleInput.readNonEmptyString("Фамилия: ");
        System.out.println("Баланс: " +
                s.getTotalBalanceByLastName(lastName));
    }

    private static void openAccount(AccountService s) {
        int accountId = ConsoleInput.readPositiveId("ID счёта: ");
        int clientId = ConsoleInput.readPositiveId("ID клиента: ");
        s.openAccount(new Account(accountId, clientId, BigDecimal.ZERO));
        System.out.println("Счёт открыт!");
    }

    private static void closeAccount(AccountService s) {
        s.closeAccount(ConsoleInput.readPositiveId("ID счёта: "));
        System.out.println("Счёт закрыт!");
    }

    private static void deposit(AccountService s) {
        s.deposit(
                ConsoleInput.readPositiveId("ID счета: "),
                ConsoleInput.readPositiveAmount("Сумма: ")
        );
        System.out.println("Счёт пополнен!");
    }

    private static void withdraw(AccountService s) {
        s.withdraw(
                ConsoleInput.readPositiveId("ID счета: "),
                ConsoleInput.readPositiveAmount("Сумма: ")
        );
        System.out.println("Средства сняты!");
    }

    private static void transfer(AccountService s) {
        s.transfer(
                ConsoleInput.readPositiveId("Откуда: "),
                ConsoleInput.readPositiveId("Куда: "),
                ConsoleInput.readPositiveAmount("Сумма: ")
        );
        System.out.println("Перевод выполнен!");
    }

    private static void showAllClients(ClientService clientService,
                                       AccountService accountService) {

        System.out.println("\n=== СПИСОК КЛИЕНТОВ ===");

        var clients = clientService.getAllClients();

        if (clients.isEmpty()) {
            System.out.println("Клиентов нет");
            return;
        }

        for (var client : clients) {
            System.out.println("---------------------------------");
            System.out.println("ID клиента : " + client.getId());
            System.out.println("Фамилия   : " + client.getLastName());
            System.out.println("Телефон   : " + client.getPhone());

            var accounts = accountService.getAllAccounts().stream()
                    .filter(a -> a.getClientId() == client.getId())
                    .toList();

            if (accounts.isEmpty()) {
                System.out.println("Счета     : отсутствуют");
            } else {
                System.out.println("Счета:");
                accounts.forEach(a ->
                        System.out.println("  • Счет #" + a.getId()
                                + " | Баланс: " + a.getBalance())
                );
            }

            System.out.println("Суммарный баланс: " +
                    accounts.stream()
                            .map(Account::getBalance)
                            .reduce(BigDecimal.ZERO, BigDecimal::add));
        }

        System.out.println("---------------------------------\n");
    }

    private static void showAllAccounts(AccountService accountService,
                                        ClientService clientService) {

        System.out.println("\n=== СПИСОК СЧЕТОВ ===");

        var accounts = accountService.getAllAccounts();

        if (accounts.isEmpty()) {
            System.out.println("Счетов нет");
            return;
        }

        for (var account : accounts) {
            System.out.println("---------------------------------");
            System.out.println("ID счета   : " + account.getId());
            System.out.println("ID клиента : " + account.getClientId());
            System.out.println("Баланс     : " + account.getBalance());

            var client = clientService.getAllClients().stream()
                    .filter(c -> c.getId() == account.getClientId())
                    .findFirst()
                    .orElse(null);

            if (client != null) {
                System.out.println("Владелец   : " + client.getLastName()
                        + " (" + client.getPhone() + ")");
            }
        }

        System.out.println("---------------------------------\n");
    }
}
