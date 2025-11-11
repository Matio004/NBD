package org.example.manager;

import org.example.model.Component;
import org.example.model.ComponentService;
import org.example.model.Consumable;
import org.example.model.MaintenanceService;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class ServiceManagerTest {
    @Test
    void testAddService() {
        ServiceManager manager = new ServiceManager();
        manager.addService(new MaintenanceService(0, 15, "Pasta", "wymianapasty", 1.5, new Consumable(2, 20)));
        manager.addService(new MaintenanceService(1, 15, "Pasta", "wymianapasty", 1.5, new Consumable(2, 20)));
        manager.addService(new MaintenanceService(2, 15, "Pasta", "wymianapasty", 1.5, new Consumable(2, 20)));
        manager.addService(new MaintenanceService(2, 15, "Pasta", "wymianapasty", 1.5, new Consumable(2, 20)));
        manager.addService(
                new ComponentService(
                        3,
                        12,
                        "CPU",
                        "wymiana procesora",
                        new Component("Ryzen 5 3600X", 1200)
                )
        );
        System.out.println(manager.findService(0));
        assertEquals(manager.findService(0).getId(), 0);
    }
}
