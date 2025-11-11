package org.example.manager;

import org.example.mapper.ServiceMapper;
import org.example.mgd.ServiceMgd;
import org.example.model.Service;
import org.example.repository.ServiceRepository;

import java.util.ArrayList;
import java.util.List;

public class ServiceManager implements AutoCloseable {
    private final ServiceRepository repository;

    public ServiceManager() {
        this.repository = new ServiceRepository();
    }

    public boolean addService(Service service) {
        return repository.create(ServiceMapper.mongoFromService(service));
    }

    public boolean updateService(Service service) {
        return repository.update(ServiceMapper.mongoFromService(service));
    }

    public boolean removeService(Service service) {
        return repository.delete(service.getId());
    }

    public List<Service> findAll() {
        List<Service> services =  new ArrayList<>();
        for (ServiceMgd serviceMgd: repository.findAll()) {
            services.add(ServiceMapper.serviceFromMongo(serviceMgd));
        }
        return services;
    }

    public Service findService(long id) {
        return ServiceMapper.serviceFromMongo(repository.read(id));
    }

    @Override
    public void close() throws Exception {
        repository.close();
    }
}
