package org.example.repository;

import com.mongodb.client.MongoCollection;
import org.example.mgd.ClientMgd;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ClientRepository extends MongoRepository<ClientMgd> {
    private final MongoCollection<ClientMgd> collection = getMongoDatabase()
            .getCollection("clients", ClientMgd.class);
    @Override
    public boolean create(ClientMgd object) {
        try {
            collection.insertOne(object);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ClientMgd read(long key) {
        try {
            return collection.find(eq("id", key)).first();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(ClientMgd object) {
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
    public List<ClientMgd> findAll() {
        try {
            return collection.find().into(new ArrayList<>());
        } catch (Exception e) {
            return null;
        }
    }
}
