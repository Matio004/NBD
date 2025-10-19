package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.LockModeType;
import org.example.model.Client;
import org.example.model.ServiceRequest;

public class ServiceRequestRepository implements Repository<ServiceRequest> {
    private final EntityManager em;

    public ServiceRequestRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean create(ServiceRequest object) {
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();

            Client client = em.find(Client.class, object.getClient().getId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);

            if (client.getCountRequests() < 5) {
                client.newRequest();
                em.merge(client);
            } else {
                transaction.rollback();
                return false;
            }
            em.persist(object);
            transaction.commit();
            return true;

        } catch (Exception e) {
            transaction.rollback();
            return false;
        }
    }

    @Override
    public ServiceRequest read(long key) {
        return em.find(ServiceRequest.class, key);
    }

    @Override
    public boolean update(ServiceRequest object) {
        return false;
    }

    @Override
    public boolean delete(ServiceRequest object) {
        return false;
    }
}
