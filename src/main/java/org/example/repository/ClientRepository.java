package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.model.Client;

public class ClientRepository implements Repository<Client> {
    private final EntityManager em;

    public ClientRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean create(Client object) {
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
    public Client read(long key) {
        return em.find(Client.class, key);
    }

    @Override
    public boolean update(Client object) {
        return false;
    }

    @Override
    public boolean delete(Client object) {
        return false;
    }
}
