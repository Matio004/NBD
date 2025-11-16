package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "_class")
public abstract class ServiceMgd {
    @BsonProperty("id")
    private long id;

    @BsonProperty("basePrice")
    private int basePrice;

    @BsonProperty("name")
    private String name;

    @BsonProperty("description")
    private String description;

    public ServiceMgd() {
    }

    @BsonCreator
    public ServiceMgd(
            @BsonProperty("id") long id,
            @BsonProperty("basePrice") int basePrice,
            @BsonProperty("name") String name,
            @BsonProperty("description") String description
    ) {
        this.id = id;
        this.basePrice = basePrice;
        this.name = name;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
