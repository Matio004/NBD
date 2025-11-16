package org.example.repository;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

public abstract class MongoRepository<T> implements Repository<T> {
    private final ConnectionString connectionString = new ConnectionString(
            "mongodb://localhost:27017,localhost:27018,localhost:27019/?replicaSet=replica_set_single"
    );
    private final MongoCredential credential = MongoCredential.createCredential(
            "admin","admin", "adminpassword".toCharArray()
    );

    CodecRegistry pojoCodecRegistry = fromProviders(
            PojoCodecProvider.builder()
                    .automatic(true)
                    .build()
            );
    CodecRegistry codecRegistry = fromRegistries(MongoClientSettings.getDefaultCodecRegistry(), pojoCodecRegistry);
    MongoClientSettings settings = MongoClientSettings.builder()
            .credential(credential)
            .applyConnectionString(connectionString)
            .codecRegistry(codecRegistry)
            .build();

    private MongoClient mongoClient;
    private MongoDatabase mongoDatabase;

    public MongoRepository() {
        mongoClientConfiguration();
    }

    private void mongoClientConfiguration() {
        mongoClient = MongoClients.create(settings);
        mongoDatabase = mongoClient.getDatabase("computerService");

        if (!collectionExists("clients")) {
            mongoDatabase.createCollection("clients", new CreateCollectionOptions().validationOptions(
                    new ValidationOptions().validator(
                        Document.parse("""
                                {
                                    $jsonSchema: {
                                        bsonType: "object",
                                        required: ["id", "email", "phoneNumber"]
                                        properties: {
                                            id: {
                                                bsonType: "long"
                                            }
                                            firstName: {
                                                bsonType: "string"
                                            }
                                            lastName: {
                                                bsonType: "string"
                                            }
                                            email: {
                                                bsonType: "string"
                                            }
                                            phoneNumber: {
                                                bsonType: "string"
                                            }
                                            countRequests: {
                                                "bsonType": "int",
                                                "minimum": 0,
                                                "maximum": 5
                                            }
                                        }
                                    }
                                }
                                """)
            ).validationAction(ValidationAction.ERROR)
                    ));
        }
        if (!collectionExists("services")) {
            mongoDatabase.createCollection("services",
                    new CreateCollectionOptions().validationOptions(
                            new ValidationOptions().validator(
                                    Document.parse("""
                                            {
                                                $jsonSchema: {
                                                    bsonType: "object"
                                                }
                                            }
                                            """
                            )).validationAction(ValidationAction.ERROR)
                    )
            );
        }

    }

    public boolean collectionExists(String name) {
        for (String collection: mongoDatabase.listCollectionNames()) {
            if (collection.equals(name)) {
                return true;
            }
        }
        return false;
    }

    public MongoDatabase getMongoDatabase() {
        return mongoDatabase;
    }

    public MongoClient getClient() {
        return mongoClient;
    }

    @Override
    public void close() throws Exception {
        mongoClient.close();
    }
}
