package org.example.manager;

import org.example.mapper.ClientMapper;
import org.example.mapper.ServiceRequestMapper;
import org.example.mgd.ClientMgd;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.Client;
import org.example.model.ServiceRequest;
import org.example.repository.ServiceRequestRepository;

import java.util.ArrayList;
import java.util.List;

public class ServiceRequestManager implements AutoCloseable {
    private final ServiceRequestRepository repository;

    public ServiceRequestManager() {
        repository = new ServiceRequestRepository();
    }

    public boolean newRequest(ServiceRequest request) {
        return repository.create(ServiceRequestMapper.mongoFromServiceRequest(request));
    }

    public boolean endRequest(ServiceRequest request) {
        return repository.update(ServiceRequestMapper.mongoFromServiceRequest(request));
    }

    public boolean removeRequest(ServiceRequest request) {
        return repository.delete(request.getId());
    }

    public List<ServiceRequest> findAll() {
        List<ServiceRequest> requests = new ArrayList<>();
        for (ServiceRequestMgd serviceRequestMgd: repository.findAll()) {
            requests.add(ServiceRequestMapper.serviceRequestFromMongo(serviceRequestMgd));
        }
        return requests;
    }

    public ServiceRequest findRequest(long id) {
        return ServiceRequestMapper.serviceRequestFromMongo(repository.read(id));
    }

    @Override
    public void close() throws Exception {
        repository.close();
    }
}
