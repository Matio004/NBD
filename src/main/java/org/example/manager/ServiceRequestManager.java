package org.example.manager;

import org.example.KafkaServiceManager;
import org.example.ServiceRequestEventMgd;
import org.example.mapper.ServiceRequestMapper;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.ServiceRequest;
import org.example.repository.ServiceRequestRepository;
import org.example.repository.ServiceRequestRepositoryCacheDecorator;

import java.util.ArrayList;
import java.util.List;

public class ServiceRequestManager implements AutoCloseable {
    private final ServiceRequestRepository repository;
    private final KafkaServiceManager kafkaServiceManager = new KafkaServiceManager();

    public ServiceRequestManager() {
        repository = new ServiceRequestRepositoryCacheDecorator();
    }

    public boolean newRequest(ServiceRequest request) {
        boolean result = repository.create(ServiceRequestMapper.mongoFromServiceRequest(request));

        if (result) {
            ServiceRequestEventMgd event = new ServiceRequestEventMgd(
                    ServiceRequestMapper.mongoFromServiceRequest(request),
                    "Main computer service"
            );
            kafkaServiceManager.sendRequestEvent(event);
        }

        return result;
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
