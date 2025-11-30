package org.example.repository;

import org.example.redis.ClientRedis;
import org.example.redis.ComponentServiceRedis;
import org.example.redis.ServiceRedis;
import org.example.redis.ServiceRequestRedis;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ServiceRequestRedisRepositoryTest {
    ServiceRequestRedisRepository repository;
    ClientRedis testClient = new ClientRedis(
            0,
            "Wiktor",
            "Kowalski",
            "wk@wp.pl",
            "123456789",
            0
    );

    ServiceRedis testService = new ComponentServiceRedis(
            0,
            15,
            "Wymiana CPU",
            "Wymiana procesora",
            "Ryzen 5 3600X",
            1400
    );

    @BeforeEach
    void setUp() {
        repository = new ServiceRequestRedisRepository();
        repository.clearCache();
    }

    @AfterEach
    void tearDown() throws Exception {
        repository.close();
    }

    @Test
    void create() {
        ServiceRequestRedis request = new ServiceRequestRedis(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));
        assertEquals(0, repository.read(0).getId());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void update() {
        ServiceRequestRedis request = new ServiceRequestRedis(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));
        assertNull(repository.read(0).getEndTime());

        ServiceRequestRedis updated = new ServiceRequestRedis(
                0,
                new Date(),
                new Date(),
                testClient,
                testService
        );
        assertTrue(repository.update(updated));
        assertNotNull(repository.read(0).getEndTime());
    }

    @Test
    void delete() {
        ServiceRequestRedis request = new ServiceRequestRedis(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));
        assertEquals(1, repository.findAll().size());

        assertTrue(repository.delete(0));
        assertEquals(0, repository.findAll().size());
    }

    @Test
    void clearCache() {
        ServiceRequestRedis request = new ServiceRequestRedis(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(repository.create(request));
        assertEquals(1, repository.findAll().size());

        repository.clearCache();

        assertEquals(0, repository.findAll().size());
    }

}