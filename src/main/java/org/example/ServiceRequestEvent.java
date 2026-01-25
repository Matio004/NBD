package org.example;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import org.example.model.ServiceRequest;

public class ServiceRequestEvent {
    @JsonbProperty("request")
    private ServiceRequest request;

    @JsonbProperty("servicePoint")
    private String servicePoint;

    @JsonbCreator
    public ServiceRequestEvent(
            @JsonbProperty("request") ServiceRequest request,
            @JsonbProperty("servicePoint") String servicePoint
    ) {
        this.request = request;
        this.servicePoint = servicePoint;
    }

    public ServiceRequest getRequest() {
        return request;
    }

    public String getServicePoint() {
        return servicePoint;
    }
}
