package org.example.manager;

import org.example.ProjectMapper;
import org.example.dao.ServiceDao;
import org.example.model.Service;

import java.util.List;
import java.util.UUID;

public class ServiceManager implements AutoCloseable {
    private final ServiceDao serviceDao;

    public ServiceManager(ProjectMapper projectMapper) {
        this.serviceDao = projectMapper.getServiceDao();
    }

    public boolean addService(Service service) {
        serviceDao.create(service);
        return true;
    }

    public boolean updateService(Service service) {
        serviceDao.update(service);
        return true;
    }

    public boolean removeService(Service service) {
        if (serviceDao.findServiceByUUID(service.getId()) == null) {
            return false;
        }
        serviceDao.delete(service);
        return true;
    }

    public List<Service> findAll()
    {
        return serviceDao.findAllServices().all();
    }

    public Service findService(UUID id) {
        return serviceDao.findServiceByUUID(id);
    }

    @Override
    public void close() throws Exception {

    }
}
