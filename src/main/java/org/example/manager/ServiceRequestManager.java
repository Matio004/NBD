package org.example.manager;

import org.example.model.ServiceRequest;
import org.example.repository.ServiceRequestRepository;

import java.util.List;

public class ServiceRequestManager implements AutoCloseable {
    private final ServiceRequestRepository repository;

    public ServiceRequestManager() {
        repository = new ServiceRequestRepository();
    }

    public boolean newRequest(ServiceRequest request) {
        return false;
    }

    public boolean endRequest(ServiceRequest request) {
        return false;
    }

    public boolean removeRequest(ServiceRequest request) {
        return false;
    }

    public List<ServiceRequest> findAll() {
        return List.of();
    }

    public ServiceRequest findRequest(long id) {
        return null;
    }

    @Override
    public void close() throws Exception {
        repository.close();
    }
}
