package org.example.repository;


import org.example.mgd.ClientMgd;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.mgd.ServiceRequestMgd;
import org.example.redis.ServiceRequestRedis;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ServiceRequestRepositoryCacheDecoratorTest {
    ServiceRequestRepositoryCacheDecorator repository;
    ServiceRequestRepository requestMongoRepository;
    ServiceRequestRedisRepository requestRedisRepository;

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
        repository = new ServiceRequestRepositoryCacheDecorator();
        requestMongoRepository = new ServiceRequestRepository();
        requestRedisRepository = new ServiceRequestRedisRepository();

        clientRepository = new ClientRepository();
        serviceRepository = new ServiceRepository();
        clientRepository.create(testClient);
        serviceRepository.create(testService);
    }

    @AfterEach
    void tearDown() throws Exception {
        repository.close();
    }

    @Test
    void create() {
        ServiceRequestMgd request = new ServiceRequestMgd(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));

        ServiceRequestMgd mgd = requestMongoRepository.read(request.getId());
        ServiceRequestRedis redis = requestRedisRepository.read(request.getId());

        assertEquals(mgd.getId(), redis.getId());
        assertEquals(mgd.getBeginTime(), redis.getBeginTime());
        assertEquals(mgd.getEndTime(), redis.getEndTime());
        assertEquals(mgd.getClient().getId(), redis.getService().getId());
    }

    @Test
    void update() {
        LocalDateTime now = LocalDateTime.now();
        Date end = Date.from(now.plusDays(7).atZone(ZoneId.systemDefault()).toInstant());

        ServiceRequestMgd request = new ServiceRequestMgd(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));

        ServiceRequestMgd updated = new ServiceRequestMgd(
                0,
                new Date(),
                end,
                testClient,
                testService
        );

        assertFalse(repository.update(request));
        assertTrue(repository.update(updated));

        ServiceRequestMgd mgd = requestMongoRepository.read(updated.getId());
        ServiceRequestRedis redis = requestRedisRepository.read(updated.getId());

        assertEquals(mgd.getId(), redis.getId());
        assertEquals(mgd.getBeginTime(), redis.getBeginTime());
        assertEquals(mgd.getEndTime(), redis.getEndTime());
        assertEquals(mgd.getClient().getId(), redis.getService().getId());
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

        assertFalse(requestMongoRepository.findAll().isEmpty());
        assertTrue(requestMongoRepository.delete(requestMgd.getId()));
        assertTrue(requestMongoRepository.findAll().isEmpty());

        assertFalse(requestRedisRepository.findAll().isEmpty());
        assertTrue(requestRedisRepository.delete(requestMgd.getId()));
        assertTrue(requestRedisRepository.findAll().isEmpty());
    }
}