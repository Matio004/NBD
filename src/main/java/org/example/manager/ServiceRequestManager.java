package org.example.manager;

import org.example.mapper.ServiceRequestMapper;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.Client;
import org.example.model.Service;
import org.example.model.ServiceRequest;
import org.example.repository.ServiceRequestRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ServiceRequestManager implements AutoCloseable {
    private final ServiceRequestRepository repository;
    private final Map<Long, Client> clientCache;
    private final Map<Long, Service> serviceCache;


    public ServiceRequestManager(Map<Long, Client> clientCache, Map<Long, Service> serviceCache) {
        this.repository = new ServiceRequestRepository();
        this.clientCache = clientCache;
        this.serviceCache = serviceCache;
    }
/*
    public boolean addServiceRequest(ServiceRequest request) {
        return repository.create(ServiceRequestMapper.mongoFromServiceRequest(request));
    }

    public boolean updateServiceRequest(ServiceRequest request) {
        return repository.update(ServiceRequestMapper.mongoFromServiceRequest(request));
    }

    public boolean removeServiceRequest(ServiceRequest request) {
        return repository.delete(request.getId());
    }

    public List<ServiceRequest> findAll() {
        List<ServiceRequest> requests = new ArrayList<>();
        for (ServiceRequestMgd mgd : repository.findAll()) {
            Client client = clientCache.get(mgd.getClient());
            Service service = serviceCache.get(mgd.getService());
            requests.add(ServiceRequestMapper.serviceRequestFromMongo(mgd, client, service));
        }
        return requests;
    }
*/
    public ServiceRequest findServiceRequest(long id) {
        ServiceRequestMgd mgd = null; //change
        // mgd = repository.read(id); type
        if (mgd == null) return null;
        Client client = clientCache.get(mgd.getClient());
        Service service = serviceCache.get(mgd.getService());
        return ServiceRequestMapper.serviceRequestFromMongo(mgd, client, service);
    }

    @Override
    public void close() throws Exception {
        repository.close();
    }
}
