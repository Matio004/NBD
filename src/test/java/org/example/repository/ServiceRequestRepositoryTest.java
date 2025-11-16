package org.example.repository;


import org.example.mgd.ClientMgd;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.mgd.ServiceRequestMgd;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;


public class ServiceRequestRepositoryTest {
    ServiceRequestRepository repository;
    ClientRepository clientRepository;
    ServiceRepository serviceRepository;

    ClientMgd testClient = new ClientMgd(
            0,
            "Wiktor",
            "Kowalski",
            "wk@wp.pl",
            "123456789",
            0
    );

    ServiceMgd testService = new ComponentServiceMgd(
            0,
            15,
            "Wymiana CPU",
            "Wymiana procesora",
            "Ryzen 5 3600X",
            1400
    );

    @BeforeEach
    void setUp() {
        try (ClientRepository temp = new ClientRepository()) {
            temp.getMongoDatabase().getCollection("clients").drop();
            temp.getMongoDatabase().getCollection("serviceRequests").drop();
            temp.getMongoDatabase().getCollection("services").drop();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        repository = new ServiceRequestRepository();
        clientRepository = new ClientRepository();
        serviceRepository = new ServiceRepository();

        clientRepository.create(testClient);
        serviceRepository.create(testService);
    }

    @AfterEach
    void tearDown() throws Exception {
        repository.close();
        clientRepository.close();
        serviceRepository.close();
    }

    @Test
    void create() {
        ServiceRequestMgd requestMgd = new ServiceRequestMgd(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(requestMgd));
        assertEquals(0, repository.read(0).getId());
        assertEquals(1, repository.read(0).getClient().getCountRequests());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void update() {
        LocalDateTime now = LocalDateTime.now();
        Date end = Date.from(now.plusDays(7).atZone(ZoneId.systemDefault()).toInstant());
        ServiceRequestMgd requestMgd = new ServiceRequestMgd(
                0,
                Date.from(now.atZone(ZoneId.systemDefault()).toInstant()),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(requestMgd));
        assertEquals(1, requestMgd.getClient().getCountRequests());
        ServiceRequestMgd updated = new ServiceRequestMgd(
                requestMgd.getId(),
                requestMgd.getBeginTime(),
                end,
                requestMgd.getClient(),
                requestMgd.getService()
        );
        assertFalse(repository.update(requestMgd));
        assertTrue(repository.update(updated));
        try (ServiceRequestRepository repository1 = new ServiceRequestRepository()) {
            assertFalse(repository1.update(updated));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertEquals(0, requestMgd.getClient().getCountRequests());
        assertEquals(end, repository.read(0).getEndTime());
    }

    @Test
    void delete() {
        ServiceRequestMgd requestMgd = new ServiceRequestMgd(
                0,
                new Date(),
                new Date(),
                testClient,
                testService
        );
        assertTrue(repository.create(requestMgd));
        assertFalse(repository.findAll().isEmpty());
        assertTrue(repository.delete(requestMgd.getId()));
        assertTrue(repository.findAll().isEmpty());
    }
}