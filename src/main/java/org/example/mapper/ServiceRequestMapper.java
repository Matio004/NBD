package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.Client;
import org.example.model.Service;
import org.example.model.ServiceRequest;

public class ServiceRequestMapper {
    private static final String ID = "id";
    private static final String BEGIN_TIME = "beginTime";
    private static final String END_TIME = "endTime";
    private static final String CLIENT = "client";
    private static final String SERVICE = "service";

    public static ServiceRequest serviceRequestFromMongo(ServiceRequestMgd serviceRequestMgd, Client client, Service service) {
        ServiceRequest request = new ServiceRequest(
                serviceRequestMgd.getBeginTime(),
                client,
                service
        );
        try {
            var idField = ServiceRequest.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(request, serviceRequestMgd.getId());
        } catch (Exception ignored) { }

        if (serviceRequestMgd.getEndTime() != null) {
            request.endService(serviceRequestMgd.getEndTime());
        }

        return request;
    }
    public static ServiceRequestMgd mongoFromServiceRequest(ServiceRequest request) {
        return new ServiceRequestMgd(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                request.getClient().getId(),
                request.getService().getId()
        );
    }

    public static ServiceRequestMgd documentToMgd(Document document) {
        return new ServiceRequestMgd(
                document.get(ID, Long.class),
                document.get(BEGIN_TIME, java.time.LocalDateTime.class),
                document.get(END_TIME, java.time.LocalDateTime.class),
                document.get(CLIENT, Long.class),
                document.get(SERVICE, Long.class)
        );
    }
}
