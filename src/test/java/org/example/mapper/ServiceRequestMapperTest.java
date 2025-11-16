package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ClientMgd;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.Client;
import org.example.model.Component;
import org.example.model.ComponentService;
import org.example.model.ServiceRequest;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ServiceRequestMapperTest {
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
    ServiceRequestMgd requestMgd = new ServiceRequestMgd(
            0,
            new Date(),
            null,
            testClient,
            testService
    );

    @Test
    void serviceRequestFromMongo() {
        ServiceRequest serviceRequest = ServiceRequestMapper.serviceRequestFromMongo(requestMgd);
        assertEquals(requestMgd.getId(), serviceRequest.getId());
        assertEquals(requestMgd.getBeginTime(), serviceRequest.getBeginTime());
        assertEquals(requestMgd.getEndTime(), serviceRequest.getEndTime());
        assertEquals(requestMgd.getClient().getId(), serviceRequest.getClient().getId());
        assertEquals(requestMgd.getService().getId(), serviceRequest.getService().getId());
    }

    @Test
    void mongoFromServiceRequest() {
        ServiceRequest serviceRequest = new ServiceRequest(
                0,
                new Date(),
                null,
                new Client(
                        0,
                        "Wiktor",
                        "Kowalski",
                        "wk@wp.pl",
                        "123456789",
                        0
                ),
                new ComponentService(
                        0,
                        12,
                        "Wymiana CPU",
                        "Wymiana procesora",
                        new Component("Ryzen 5 3600X", 1399.99)
                )
        );
        ServiceRequestMgd serviceRequestMgd = ServiceRequestMapper.mongoFromServiceRequest(serviceRequest);

        assertEquals(serviceRequestMgd.getId(), serviceRequest.getId());
        assertEquals(serviceRequestMgd.getBeginTime(), serviceRequest.getBeginTime());
        assertEquals(serviceRequestMgd.getEndTime(), serviceRequest.getEndTime());
        assertEquals(serviceRequestMgd.getClient().getId(), serviceRequest.getClient().getId());
        assertEquals(serviceRequestMgd.getService().getId(), serviceRequest.getService().getId());
    }
}