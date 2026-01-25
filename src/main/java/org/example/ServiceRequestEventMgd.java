package org.example;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.ServiceRequest;

import java.util.StringJoiner;

public class ServiceRequestEventMgd {
    @JsonbProperty("request")
    private ServiceRequestMgd request;

    @JsonbProperty("servicePoint")
    private String servicePoint;

    @JsonbCreator
    public ServiceRequestEventMgd(
            @JsonbProperty("request") ServiceRequestMgd request,
            @JsonbProperty("servicePoint") String servicePoint
    ) {
        this.request = request;
        this.servicePoint = servicePoint;
    }

    public ServiceRequestMgd getRequest() {
        return request;
    }

    public String getServicePoint() {
        return servicePoint;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", ServiceRequestEventMgd.class.getSimpleName() + "[", "]")
                .add("request=" + request)
                .add("servicePoint='" + servicePoint + "'")
                .toString();
    }
}
