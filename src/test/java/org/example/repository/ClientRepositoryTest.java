package org.example.repository;

import org.example.mgd.ClientMgd;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class ClientRepositoryTest {
    ClientRepository clientRepository = new ClientRepository();

    @BeforeEach
    public void setUp() {
        clientRepository.getMongoDatabase().getCollection("clients").drop();
    }

    @AfterEach
    public void tearDown() throws Exception {
        clientRepository.close();
    }

    @Test
    void addClient() {
        ClientMgd client = new ClientMgd(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );
        clientRepository.create(client);
        assertEquals(0, clientRepository.read(0).getId());
        assertEquals(1, clientRepository.findAll().size());
    }

    @Test
    void removeClient() {
        ClientMgd client = new ClientMgd(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );
        clientRepository.create(client);
        assertFalse(clientRepository.findAll().isEmpty());
        clientRepository.delete(client.getId());
        assertTrue(clientRepository.findAll().isEmpty());
    }

    @Test
    void updateClient() {
        ClientMgd client = new ClientMgd(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );
        clientRepository.create(client);
        ClientMgd updated = new ClientMgd(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                "wiktork@wp.pl",
                client.getPhoneNumber(),
                client.getCountRequests()
        );
        clientRepository.update(updated);
        assertEquals("wiktork@wp.pl", clientRepository.read(0).getEmail());
    }

}
