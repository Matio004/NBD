package org.example.manager;

import org.example.mapper.ClientMapper;
import org.example.mgd.ClientMgd;
import org.example.model.Client;
import org.example.repository.ClientRepository;

import java.util.ArrayList;
import java.util.List;

public class ClientManager implements AutoCloseable {
    private final ClientRepository repository;

    public ClientManager() {
        this.repository = new ClientRepository();
    }

    public boolean addClient(Client client) {
        return repository.create(ClientMapper.mongoFromClient(client));
    }

    public boolean updateClient(Client client) {
        return repository.update(ClientMapper.mongoFromClient(client));
    }

    public boolean removeClient(Client client) {
        return repository.delete(client.getId());
    }

    public List<Client> findAll() {
        List<Client> clients = new ArrayList<>();
        for (ClientMgd clientMgd: repository.findAll()) {
            clients.add(ClientMapper.clientFromMongo(clientMgd));
        }
        return clients;
    }

    public Client findClient(long id) {
        return ClientMapper.clientFromMongo(repository.read(id));
    }

    @Override
    public void close() throws Exception {
        repository.close();
    }
}
