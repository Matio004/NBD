package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.model.Service;

public class ServiceRepository implements Repository<Service> {
    private final EntityManager em;

    public ServiceRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean create(Service object) {
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();

            em.persist(object);

            transaction.commit();
            return true;
        } catch (Exception e) {
            transaction.rollback();
            return false;
        }
    }

    @Override
    public Service read(long key) {
        return em.find(Service.class, key);
    }
}
