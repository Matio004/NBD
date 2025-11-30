package org.example.manager;

import org.example.model.*;
import org.example.repository.ClientRepository;
import org.example.repository.ServiceRequestRedisRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ServiceRequestManagerTest {
    ServiceRequestManager serviceRequestManager;
    ClientManager clientManager;
    ServiceManager serviceManager;
    Client testClient = new Client(
            0,
            "Wiktor",
            "Kowalski",
            "wk@wp.pl",
            "123456789",
            0
    );
    Service testService =  new ComponentService(
            0,
            12,
            "CPU",
            "wymiana procesora",
            new Component("Ryzen 5 3600X", 1200)
    );

    @BeforeEach
    void setUp() {
        try(ClientRepository repository = new ClientRepository()){
            repository.getMongoDatabase().getCollection("clients").drop();
            repository.getMongoDatabase().getCollection("services").drop();
            repository.getMongoDatabase().getCollection("serviceRequests").drop();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        serviceRequestManager = new ServiceRequestManager();
        clientManager = new ClientManager();
        serviceManager = new ServiceManager();

        try(ServiceRequestRedisRepository repository = new ServiceRequestRedisRepository()) {
            repository.clearCache();
        } catch (Exception _) {

        }

        clientManager.addClient(testClient);
        serviceManager.addService(testService);
    }

    @AfterEach
    void tearDown() throws Exception {
        serviceRequestManager.close();
        clientManager.close();
        serviceManager.close();
    }

    @Test
    void newRequest() {
        ServiceRequest serviceRequest = new ServiceRequest(
                0,
                new Date(),
                null,
                testClient,
                testService
        );
        assertTrue(serviceRequestManager.newRequest(serviceRequest));
        assertEquals(0, serviceRequestManager.findRequest(0).getId());
        assertEquals(1, serviceRequestManager.findRequest(0).getClient().getCountRequests());
        assertEquals(1, serviceRequestManager.findAll().size());
    }

    @Test
    void endRequest() {
        LocalDateTime now = LocalDateTime.now();
        Date end = Date.from(now.plusDays(7).atZone(ZoneId.systemDefault()).toInstant());
        ServiceRequest serviceRequest = new ServiceRequest(
                0,
                Date.from(now.atZone(ZoneId.systemDefault()).toInstant()),
                null,
                testClient,
                testService
        );
        assertTrue(serviceRequestManager.newRequest(serviceRequest));
        assertEquals(1, serviceRequestManager.findRequest(0).getClient().getCountRequests());
        assertEquals(1, clientManager.findClient(0).getCountRequests());
        ServiceRequest updated = new ServiceRequest(
                serviceRequest.getId(),
                serviceRequest.getBeginTime(),
                end,
                serviceRequest.getClient(),
                serviceRequest.getService()
        );
        assertTrue(serviceRequestManager.endRequest(updated));
        assertEquals(0, serviceRequestManager.findRequest(0).getClient().getCountRequests());
        assertEquals(0, clientManager.findClient(0).getCountRequests());
    }

    @Test
    void removeRequest() {
        ServiceRequest request = new ServiceRequest(
                0,
                new Date(),
                new Date(),
                testClient,
                testService
        );

        assertTrue(serviceRequestManager.newRequest(request));
        assertFalse(serviceRequestManager.findAll().isEmpty());
        assertTrue(serviceRequestManager.removeRequest(request));
        assertTrue(serviceRequestManager.findAll().isEmpty());
    }

    @Test
    void businessLogic() {
        for (int i=0; i<5; i++) {
            assertTrue(serviceRequestManager.newRequest(new ServiceRequest(
                    i,
                    new Date(),
                    null,
                    testClient,
                    testService
            )));
        }
        assertFalse(serviceRequestManager.newRequest(new ServiceRequest(
                5,
                new Date(),
                null,
                testClient,
                testService
        )));

        ServiceRequest end = serviceRequestManager.findRequest(0);
        LocalDateTime now = LocalDateTime.now();
        Date endTime = Date.from(now.plusDays(7).atZone(ZoneId.systemDefault()).toInstant());
        Date endTime2 = Date.from(now.plusDays(70).atZone(ZoneId.systemDefault()).toInstant());

        end.endService(endTime);
        assertTrue(serviceRequestManager.endRequest(end));
        end.endService(endTime2);
        assertFalse(serviceRequestManager.endRequest(end));
    }
}