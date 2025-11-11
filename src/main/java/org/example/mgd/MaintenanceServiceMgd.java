package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "_class", value = "maintenanceService")
public class MaintenanceServiceMgd extends ServiceMgd {
    @BsonProperty("complexityModifier")
    private double complexityModifier;
    @BsonCreator
    public MaintenanceServiceMgd(
            @BsonProperty("id") long id,
            @BsonProperty("basePrice") int basePrice,
            @BsonProperty("name") String name,
            @BsonProperty("description") String description,
            @BsonProperty("complexityModifier") double complexityModifier
    ) {
        super(id, basePrice, name, description);
        this.complexityModifier = complexityModifier;
    }
}
