package org.example.manager;

import org.example.model.*;
import org.example.repository.ServiceRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class ServiceManagerTest {
    ServiceManager manager;

    Service testService =  new ComponentService(
            0,
            12,
            "CPU",
            "wymiana procesora",
            new Component("Ryzen 5 3600X", 1200)
    );

    @BeforeEach
    void setUp() {
        try (ServiceRepository repository = new ServiceRepository()){
            repository.getMongoDatabase().getCollection("services").drop();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        manager = new ServiceManager();
    }

    @AfterEach
    void tearDown() throws Exception {
        manager.close();
    }

    @Test
    void addService() {
        assertTrue(manager.addService(testService));
        assertEquals(1, manager.findAll().size());
        manager.removeService(testService);
    }

    @Test
    void updateService() {
        manager.addService(testService);
        assertEquals(0, manager.findService(0).getId());
        Service updated =  new ComponentService(
                testService.getId(),
                testService.getBasePrice() * 2,
                testService.getName(),
                testService.getDescription(),
                ((ComponentService)testService).getComponent()
        );
        assertTrue(manager.updateService(updated));
        assertEquals(testService.getBasePrice() * 2, manager.findService(0).getBasePrice());
        manager.removeService(updated);
    }

    @Test
    void removeService() {
        manager.addService(testService);
        assertFalse(manager.findAll().isEmpty());
        manager.removeService(testService);
        assertTrue(manager.findAll().isEmpty());
    }
}
