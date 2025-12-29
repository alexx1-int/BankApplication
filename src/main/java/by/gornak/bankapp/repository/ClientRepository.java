package by.gornak.bankapp.repository;

import by.gornak.bankapp.model.Client;

import java.util.List;

public interface ClientRepository {

    void add(Client client);

    void update(Client client);

    void remove(int clientId);

    Client findById(int id);

    List<Client> findByLastName(String lastName);

    List<Client> findAll();
}