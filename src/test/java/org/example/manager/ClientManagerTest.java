package org.example.manager;

import org.example.model.Client;
import org.example.repository.ClientRepository;
import org.example.repository.ServiceRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class ClientManagerTest {
    ClientManager manager;
    Client testClient = new Client(
            0,
            "Wiktor",
            "Kowalski",
            "wk@wp.pl",
            "123456789",
            0
    );

    @BeforeEach
    void setUp() {
        manager = new ClientManager();
        try (ClientRepository repository = new ClientRepository()){
            repository.getMongoDatabase().getCollection("clients").drop();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @AfterEach
    void tearDown() throws Exception {
        manager.close();
    }

    @Test
    void addClient() {
        assertTrue(manager.addClient(testClient));
        assertEquals(1, manager.findAll().size());
        manager.removeClient(testClient);
    }

    @Test
    void updateClient() {
        manager.addClient(testClient);
        assertEquals("wk@wp.pl", manager.findClient(0).getEmail());
        Client updated = new Client(
                testClient.getId(),
                testClient.getFirstName(),
                testClient.getLastName(),
                "wiktork@wp.pl",
                testClient.getPhoneNumber(),
                testClient.getCountRequests()
        );
        assertTrue(manager.updateClient(updated));
        assertEquals("wiktork@wp.pl", manager.findClient(0).getEmail());
        manager.removeClient(updated);
    }

    @Test
    void removeClient() {
        manager.addClient(testClient);
        assertFalse(manager.findAll().isEmpty());
        System.out.println(manager.findAll());
        manager.removeClient(testClient);
        assertTrue(manager.findAll().isEmpty());
    }
}
