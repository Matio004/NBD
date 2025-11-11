package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.LockModeType;
import org.example.model.Client;
import org.example.model.ServiceRequest;

import java.time.LocalDateTime;
import java.util.List;

public class ServiceRequestRepository extends MongoRepository<ServiceRequest> {
    @Override
    public boolean create(ServiceRequest object) {
        return false;
    }

    @Override
    public ServiceRequest read(long key) {
        return null;
    }

    @Override
    public boolean update(ServiceRequest object) {
        return false;
    }

    @Override
    public boolean delete(long id) {
        return false;
    }

    @Override
    public List<ServiceRequest> findAll() {
        return List.of();
    }
}
