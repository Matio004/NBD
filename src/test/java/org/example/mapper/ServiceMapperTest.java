package org.example.mapper;

import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.model.Component;
import org.example.model.ComponentService;
import org.example.model.Service;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceMapperTest {

    @Test
    void serviceFromMongo() {
        ComponentServiceMgd serviceMgd = new ComponentServiceMgd(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                "Ryzen 5 3600X",
                1400
        );
        ComponentService service = (ComponentService) ServiceMapper.serviceFromMongo(serviceMgd);

        assertEquals(service.getId(), serviceMgd.getId());
        assertEquals(service.getName(), serviceMgd.getName());
        assertEquals(service.getDescription(), serviceMgd.getDescription());
        assertEquals(service.getBasePrice(), serviceMgd.getBasePrice());
        assertEquals(service.getComponent().getName(), serviceMgd.getComponentName());
        assertEquals(service.getComponent().getPrice(), serviceMgd.getComponentPrice());
    }

    @Test
    void mongoFromService() {
        ComponentService service = new ComponentService(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                new Component(
                        "Ryzen 5 3600X",
                        1400
                )
        );
        ComponentServiceMgd serviceMgd = (ComponentServiceMgd) ServiceMapper.mongoFromService(service);

        assertEquals(service.getId(), serviceMgd.getId());
        assertEquals(service.getName(), serviceMgd.getName());
        assertEquals(service.getDescription(), serviceMgd.getDescription());
        assertEquals(service.getBasePrice(), serviceMgd.getBasePrice());
        assertEquals(service.getComponent().getName(), serviceMgd.getComponentName());
        assertEquals(service.getComponent().getPrice(), serviceMgd.getComponentPrice());
    }
}