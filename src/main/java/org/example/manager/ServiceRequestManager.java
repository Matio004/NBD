package org.example.manager;


import org.example.ProjectMapper;
import org.example.dao.ServiceRequestDao;
import org.example.model.ServiceRequest;
import org.example.model.ServiceRequestByClient;
import org.example.model.ServiceRequestByService;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class ServiceRequestManager implements AutoCloseable {
    private final ServiceRequestDao serviceRequestDao;

    public ServiceRequestManager(ProjectMapper projectMapper) {
        this.serviceRequestDao = projectMapper.getServiceRequestDao();
    }

    public boolean newRequest(ServiceRequest request) {
        int requestNumber = clientsRequestNumber(request.getClientId());
        if (requestNumber < 5) {
            request.setActiveRequests(requestNumber);
            serviceRequestDao.create(request);
            serviceRequestDao.create(new ServiceRequestByClient(
                    request.getId(),
                    request.getBeginTime(),
                    request.getEndTime(),
                    request.getClientId(),
                    request.getServiceId(),
                    requestNumber
            ));
            serviceRequestDao.create(new ServiceRequestByService(
                    request.getId(),
                    request.getBeginTime(),
                    request.getEndTime(),
                    request.getClientId(),
                    request.getServiceId()
            ));
            return true;
        }
        return false;
    }

    public boolean endRequest(ServiceRequest request) {
        ServiceRequest currentRequest = serviceRequestDao.findServiceRequestByUUID(request.getId());

        if (currentRequest == null) {
            return false;
        }
        if (currentRequest.getEndTime() != null) {
            return false;
        }
        if (request.getEndTime() == null) {
            request.setEndTime(Instant.now());
        }

        request.setActiveRequests(currentRequest.getActiveRequests());

        serviceRequestDao.update(request);
        var x = new ServiceRequestByClient(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                request.getClientId(),
                request.getServiceId(),
                currentRequest.getActiveRequests()
        );

        serviceRequestDao.update(x);

        var y = new ServiceRequestByService(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                request.getClientId(),
                request.getServiceId()
        );
        serviceRequestDao.update(y);
        return true;
    }

    public boolean removeRequest(ServiceRequest request) {
        if (findRequest(request.getId()) == null) {
            return false;
        }
        if (request.getEndTime() == null) {
            return false;
        }
        serviceRequestDao.delete(request);
        var x = new ServiceRequestByClient(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                request.getClientId(),
                request.getServiceId(),
                request.getActiveRequests()
        );
        serviceRequestDao.delete(x);
        var y = new ServiceRequestByService(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                request.getClientId(),
                request.getServiceId()
        );
        serviceRequestDao.delete(y);
        return true;
    }

    public List<ServiceRequest> findAll() {
        return serviceRequestDao.findAllServiceRequest().all();
    }

    public ServiceRequest findRequest(UUID id) {
        return serviceRequestDao.findServiceRequestByUUID(id);
    }

    public List<ServiceRequestByClient> findRequestByClient(UUID id) {
        return serviceRequestDao.findServiceRequestByClient(id).all();
    }

    public ServiceRequestByClient findCurrentRequestByClient(UUID id) {
        return findRequestByClient(id)
                .stream().filter(req -> req.getEndTime() == null)
                .findFirst().orElse(null);
    }

    @Override
    public void close() throws Exception {

    }

    private int clientsRequestNumber(UUID id) {
        ServiceRequestByClient request = findCurrentRequestByClient(id);

        if (request == null) {
            return 0;
        }
        else {
            return request.getActiveRequests() + 1;
        }
    }
}
