package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ClientMgd;
import org.example.model.Client;
import org.example.redis.ClientRedis;

public class ClientMapper {
    private static final String ID = "id";
    private static final String FIRST_NAME = "firstName";
    private static final String LAST_NAME = "lastName";
    private static final String PHONE_NUMBER = "phoneNumber";
    private static final String EMAIL = "email";
    private static final String COUNT_REQUESTS = "countRequests";

    public static Client clientFromMongo(ClientMgd clientMgd) {
        return new Client(
                clientMgd.getId(),
                clientMgd.getFirstName(),
                clientMgd.getLastName(),
                clientMgd.getEmail(),
                clientMgd.getPhoneNumber(),
                clientMgd.getCountRequests()
        );
    }

    public static ClientMgd mongoFromClient(Client client) {
        return new ClientMgd(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getEmail(),
                client.getPhoneNumber(),
                client.getCountRequests()
                );
    }

    public static ClientMgd documentToMgd(Document document) {
        return new ClientMgd(
                document.get(ID, Long.class),
                document.get(FIRST_NAME, String.class),
                document.get(LAST_NAME, String.class),
                document.get(EMAIL, String.class),
                document.get(PHONE_NUMBER, String.class),
                document.get(COUNT_REQUESTS, Integer.class)
        );
    }

    public static ClientRedis redisFromMongo(ClientMgd client) {
        return new ClientRedis(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getEmail(),
                client.getPhoneNumber(),
                client.getCountRequests()
        );
    }

    public static ClientMgd mongoFromRedis(ClientRedis client) {
        return new ClientMgd(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getEmail(),
                client.getPhoneNumber(),
                client.getCountRequests()
        );
    }
}
