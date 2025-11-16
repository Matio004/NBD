package org.example.repository;

import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ServiceRepositoryTest {
    ServiceRepository serviceRepository;

    @BeforeEach
    public void before() {
        try (ServiceRepository temp = new ServiceRepository()) {
            temp.getMongoDatabase().getCollection("services").drop();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        serviceRepository = new ServiceRepository();
    }

    @AfterEach
    public void after() throws Exception {
        serviceRepository.close();
    }

    @Test
    void addService() {
        ServiceMgd service = new ComponentServiceMgd(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                "Ryzen 5 3600X",
                1400
        );
        serviceRepository.create(service);
        assertEquals(0, serviceRepository.read(0).getId());
        assertEquals(1, serviceRepository.findAll().size());
    }

    @Test
    void removeService() {
        ServiceMgd service = new ComponentServiceMgd(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                "Ryzen 5 3600X",
                1400
        );
        serviceRepository.create(service);
        assertFalse(serviceRepository.findAll().isEmpty());
        serviceRepository.delete(service.getId());
        assertTrue(serviceRepository.findAll().isEmpty());
    }

    @Test
    void updateService() {
        ComponentServiceMgd service = new ComponentServiceMgd(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                "Ryzen 5 3600X",
                1400
        );
        serviceRepository.create(service);
        ComponentServiceMgd updated = new ComponentServiceMgd(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComponentName(),
                service.getComponentPrice() * 2
        );
        serviceRepository.update(updated);
        assertEquals(
                service.getComponentPrice() * 2,
                ((ComponentServiceMgd)serviceRepository.read(0)).getComponentPrice()
        );
    }
}
