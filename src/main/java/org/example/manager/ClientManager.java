package org.example.manager;

import org.example.ProjectMapper;
import org.example.dao.ClientDao;
import org.example.model.Client;

import java.util.List;
import java.util.UUID;

public class ClientManager {
    private final ClientDao clientDao;

    public ClientManager(ProjectMapper projectMapper) {
        this.clientDao = projectMapper.getClientDao();
    }

    public boolean addClient(Client client) {
        clientDao.create(client);
        return true;
    }

    public boolean updateClient(Client client) {
        clientDao.update(client);
        return true;
    }

    public boolean removeClient(Client client) {
        if (clientDao.findClientByUUID(client.getId()) == null) {
            return false;
        }
        clientDao.delete(client);
        return true;
    }

    public List<Client> findAll() {
        return clientDao.findAllClients().all();
    }

    public Client findClient(UUID id) {
        return clientDao.findClientByUUID(id);
    }
}
