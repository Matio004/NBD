package org.example.repository;

import com.mongodb.client.MongoCollection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.mgd.ServiceMgd;
import org.example.model.Service;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ServiceRepository extends MongoRepository<ServiceMgd> {
    private final MongoCollection<ServiceMgd> collection = getMongoDatabase()
            .getCollection("services", ServiceMgd.class);

    @Override
    public boolean create(ServiceMgd object) {
        try {
            collection.insertOne(object);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ServiceMgd read(long key) {
        try {
            return collection.find(eq("id", key)).first();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(ServiceMgd object) {
        try {
            collection.replaceOne(eq("id", object.getId()), object);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            collection.deleteOne(eq("id", id));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ServiceMgd> findAll() {
        try {
            return collection.find().into(new ArrayList<>());
        } catch (Exception e) {
            return null;
        }
    }
}
