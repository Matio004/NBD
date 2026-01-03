package org.example;

import org.checkerframework.checker.units.qual.C;
import org.example.manager.ClientManager;
import org.example.manager.ServiceManager;
import org.example.manager.ServiceRequestManager;
import org.example.model.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public class ComputerServiceTest {
    private static Config config;

    private static ClientManager clientManager;
    private static ServiceManager serviceManager;
    private static ServiceRequestManager requestManager;

    private Client testClient;
    private Service testService;
    private ServiceRequest testRequest;

    private final UUID clientUuid = UUID.fromString("949536d1-0376-4dad-b7bc-0eeb48b23546");
    private final UUID serviceUuid = UUID.fromString("f8da0fac-5074-40fe-a991-365fd90cbbd0");

    @BeforeAll
    static void beforeAll() {
        config = new Config();

        clientManager = config.getClientManager();
        serviceManager = config.getServiceManager();
        requestManager = config.getServiceRequestManager();
    }

    @AfterAll
    static void afterAll() {
        config.close();
    }

    @AfterEach
    void tearDown() {
        if (testClient != null) {
            clientManager.removeClient(testClient);
        }
        if (testService != null) {
            serviceManager.removeService(testService);
        }
        if (testRequest != null) {
            requestManager.endRequest(testRequest);
            requestManager.removeRequest(testRequest);
        }
    }

    @Test
    void addClient() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );

        assertTrue(clientManager.addClient(testClient));
        Client retrieved = clientManager.findClient(clientUuid);
        assertNotNull(retrieved);
        assertEquals("Jan", retrieved.getFirstName());
    }

    @Test
    void removeClient() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));
        assertTrue(clientManager.removeClient(testClient));
        assertNull(clientManager.findClient(clientUuid));
        assertFalse(clientManager.removeClient(testClient));
    }

    @Test
    void updateClient() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));
        testClient.setFirstName("Jacek");
        assertTrue(clientManager.updateClient(testClient));
        assertEquals("Jacek", clientManager.findClient(clientUuid).getFirstName());
    }

    @Test
    void addService() {
        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));
        Service retrieved = serviceManager.findService(serviceUuid);
        assertNotNull(retrieved);
        assertEquals("Wymiana pasty termoprzewodzącej", retrieved.getName());
    }

    @Test
    void removeService() {
        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));
        assertTrue(serviceManager.removeService(testService));
        assertNull(serviceManager.findService(serviceUuid));
        assertFalse(serviceManager.removeService(testService));
    }

    @Test
    void updateService() {
        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));
        testService.setBasePrice(20);
        assertTrue(serviceManager.updateService(testService));
        assertEquals(20, serviceManager.findService(serviceUuid).getBasePrice());
    }

    @Test
    void createRequest() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));

        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));

        testRequest = new ServiceRequest(
                UUID.randomUUID(),
                Instant.now(),
                clientUuid,
                serviceUuid
        );

        for (int i = 0; i < 5; i++) {
            assertTrue(requestManager.newRequest(new ServiceRequest(
                    UUID.randomUUID(),
                    Instant.now(),
                    clientUuid,
                    serviceUuid
            )));
        }
        assertFalse(requestManager.newRequest(testRequest));

        for (ServiceRequest request: requestManager.findAll()) {
            requestManager.endRequest(request);
            requestManager.removeRequest(request);
        }
    }

    @Test
    void removeRequest() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));

        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));

        testRequest = new ServiceRequest(
                UUID.randomUUID(),
                Instant.now(),
                clientUuid,
                serviceUuid
        );

        assertTrue(requestManager.newRequest(testRequest));
        assertTrue(requestManager.endRequest(testRequest));
        assertTrue(requestManager.removeRequest(testRequest));
        assertNull(requestManager.findRequest(testRequest.getId()));
        assertFalse(requestManager.removeRequest(testRequest));
    }

    @Test
    void updateRequest() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));

        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));

        testRequest = new ServiceRequest(
                UUID.randomUUID(),
                Instant.now(),
                clientUuid,
                serviceUuid
        );
        assertTrue(requestManager.newRequest(testRequest));

        Instant end = Instant.now().plus(Duration.ofDays(10));
        testRequest.setEndTime(end);
        assertTrue(requestManager.endRequest(testRequest));
        assertFalse(requestManager.endRequest(testRequest));
    }

    @Test
    void consistency() {
        testClient = new Client(
                clientUuid,
                "Jan",
                "Kowalski",
                "j@k.pl",
                "123456789"
        );
        assertTrue(clientManager.addClient(testClient));

        testService = new MaintenanceService(
                serviceUuid,
                10,
                "Wymiana pasty termoprzewodzącej",
                "Wymiana zużytej pasty",
                1.5,
                5,
                2
        );
        assertTrue(serviceManager.addService(testService));

        for (int i = 0; i < 4; i++) {
            assertTrue(requestManager.newRequest(new ServiceRequest(
                    UUID.randomUUID(),
                    Instant.now(),
                    clientUuid,
                    serviceUuid
            )));
        }

        ServiceRequest request = new ServiceRequest(
                UUID.randomUUID(),
                Instant.now(),
                clientUuid,
                serviceUuid
        );

        ServiceRequest request1 = new ServiceRequest(
                UUID.randomUUID(),
                Instant.now(),
                clientUuid,
                serviceUuid
        );

        try (Config config1 = new Config()) {
            ServiceRequestManager requestManager1 = config1.getServiceRequestManager();
            assertTrue(requestManager.newRequest(request));
            assertFalse(requestManager1.newRequest(request1));
        }
        for (ServiceRequest temp: requestManager.findAll()) {
            requestManager.endRequest(temp);
            requestManager.removeRequest(temp);
        }
    }
}
