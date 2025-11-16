package org.example.mapper;

import org.example.mgd.ClientMgd;
import org.example.model.Client;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClientMapperTest {
    @Test
    void clientFromMongo() {
        ClientMgd clientMgd = new ClientMgd(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );
        Client client = ClientMapper.clientFromMongo(clientMgd);
        assertEquals(client.getId(), clientMgd.getId());
        assertEquals(client.getFirstName(), clientMgd.getFirstName());
        assertEquals(client.getLastName(), clientMgd.getLastName());
        assertEquals(client.getPhoneNumber(), clientMgd.getPhoneNumber());
        assertEquals(client.getCountRequests(), clientMgd.getCountRequests());
    }

    @Test
    void mongoFromClient() {
        Client client = new Client(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );

        ClientMgd clientMgd = ClientMapper.mongoFromClient(client);

        assertEquals(client.getId(), clientMgd.getId());
        assertEquals(client.getFirstName(), clientMgd.getFirstName());
        assertEquals(client.getLastName(), clientMgd.getLastName());
        assertEquals(client.getPhoneNumber(), clientMgd.getPhoneNumber());
        assertEquals(client.getCountRequests(), clientMgd.getCountRequests());
    }
}
