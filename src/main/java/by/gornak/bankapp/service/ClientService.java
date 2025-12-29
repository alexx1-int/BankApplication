package by.gornak.bankapp.service;

import by.gornak.bankapp.exception.ClientNotFoundException;
import by.gornak.bankapp.exception.InvalidOperationException;
import by.gornak.bankapp.model.Account;
import by.gornak.bankapp.model.Client;
import by.gornak.bankapp.repository.AccountRepository;
import by.gornak.bankapp.repository.ClientRepository;

import java.math.BigDecimal;
import java.util.List;

public class ClientService {

    private final ClientRepository clientRepo;
    private final AccountRepository accountRepo;

    public ClientService(ClientRepository clientRepo, AccountRepository accountRepo) {
        this.clientRepo = clientRepo;
        this.accountRepo = accountRepo;
    }

    private void validateClient(Client client) {
        if (client.getLastName() == null || client.getLastName().isBlank()) {
            throw new InvalidOperationException("Фамилия пуста");
        }
        if (!client.getPhone().matches("\\+\\d{10,12}")) {
            throw new InvalidOperationException("Некорректный телефон");
        }
    }

    public void addClient(Client client) {
        validateClient(client);
        try {
            clientRepo.findById(client.getId());
            throw new InvalidOperationException("Клиент с таким ID уже существует");
        } catch (ClientNotFoundException e) {
            clientRepo.add(client);
        }
    }

    public void updateClient(Client client) {
        validateClient(client);
        clientRepo.findById(client.getId());
        clientRepo.update(client);
    }

    public void removeClient(int clientId) {
        clientRepo.findById(clientId);

        if (!accountRepo.findByClientId(clientId).isEmpty()) {
            throw new InvalidOperationException("У клиента есть открытые счета");
        }

        clientRepo.remove(clientId);
    }

    public BigDecimal getTotalBalanceByLastName(String lastName) {
        return clientRepo.findByLastName(lastName).stream()
                .flatMap(c -> accountRepo.findByClientId(c.getId()).stream())
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }
}
