package by.gornak.bankapp.repository;

import by.gornak.bankapp.exception.ClientNotFoundException;
import by.gornak.bankapp.model.Client;
import by.gornak.bankapp.util.FileUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FileClientRepository implements ClientRepository {

    private final String filePath;
    private final List<Client> clients;

    public FileClientRepository(String filePath) {
        this.filePath = filePath;
        this.clients = FileUtil.readClients(filePath);
    }

    @Override
    public void add(Client client) {
        clients.add(client);
        FileUtil.writeClients(filePath, clients);
    }

    @Override
    public void update(Client updated) {
        Client existing = findById(updated.getId());
        existing.setLastName(updated.getLastName());
        existing.setPhone(updated.getPhone());
        FileUtil.writeClients(filePath, clients);
    }

    @Override
    public void remove(int clientId) {
        clients.remove(findById(clientId));
        FileUtil.writeClients(filePath, clients);
    }

    @Override
    public Client findById(int id) {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    @Override
    public List<Client> findByLastName(String lastName) {
        return clients.stream()
                .filter(c -> c.getLastName().equalsIgnoreCase(lastName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clients);
    }
}