package org.example.repository;

import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.FindOneAndUpdateOptions;
import com.mongodb.client.model.ReturnDocument;
import com.mongodb.client.result.UpdateResult;
import com.mongodb.internal.bulk.UpdateRequest;
import org.bson.Document;
import org.example.mapper.ServiceRequestMapper;
import org.example.mgd.ClientMgd;
import org.example.mgd.ServiceRequestMgd;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.inc;

public class ServiceRequestRepository extends MongoRepository<ServiceRequestMgd> {
    private final MongoCollection<ServiceRequestMgd> collection = getMongoDatabase()
            .getCollection("serviceRequests", ServiceRequestMgd.class);
    private final MongoCollection<Document> documentCollection = getMongoDatabase()
            .getCollection("serviceRequests");

    private final MongoCollection<ClientMgd> clients = getMongoDatabase()
            .getCollection("clients", ClientMgd.class);


    @Override
    public boolean create(ServiceRequestMgd object) {
        try (ClientSession session = getClient().startSession()) {
            if (object.getEndTime() != null) {
                if (object.getEndTime().before(object.getBeginTime())) {
                    throw new Exception();
                }
            }
            session.startTransaction();
            ClientMgd updated = clients.findOneAndUpdate(
                    session,
                    eq("id", object.getClient().getId()),
                    inc("countRequests", 1),
                    new FindOneAndUpdateOptions().returnDocument(ReturnDocument.AFTER)
            );
            if (updated == null) {
                throw new Exception("Nie ma takiego klienta");
            }
            object.getClient().setCountRequests(updated.getCountRequests());

            collection.insertOne(session, object);
            session.commitTransaction();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ServiceRequestMgd read(long key) {
        try {
            Document request = documentCollection.find(eq("id", key)).first();
            return request != null ? ServiceRequestMapper.documentToMgd(request) : null;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(ServiceRequestMgd object) {
        // for ending request
        try (ClientSession session = getClient().startSession()) {
            if (object.getEndTime() != null) {
                if (object.getEndTime().before(object.getBeginTime())) {
                    throw new Exception();
                }
                session.startTransaction();
                ClientMgd updated = clients.findOneAndUpdate(
                        session,
                        eq("id", object.getClient().getId()),
                        inc("countRequests", -1),
                        new FindOneAndUpdateOptions().returnDocument(ReturnDocument.AFTER)
                );
                if (updated == null) {
                    throw new Exception("Nie ma takiego klienta");
                }
                object.getClient().setCountRequests(updated.getCountRequests());

                UpdateResult result =  collection.replaceOne(
                        and(eq("id", object.getId()), eq("endTime", null)), object
                );
                if (result.getMatchedCount() == 0) {
                    return false;
                }
                session.commitTransaction();
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            collection.deleteOne(and(eq("id", id), ne("endTime", null)));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ServiceRequestMgd> findAll() {
        try {
            List<ServiceRequestMgd> requests = new ArrayList<>();

            for (Document document: documentCollection.find()) {
                requests.add(ServiceRequestMapper.documentToMgd(document));
            }
            return requests;
        } catch (Exception e) {
            return null;
        }
    }
}
