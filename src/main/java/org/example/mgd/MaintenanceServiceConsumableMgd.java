package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "_class", value = "maintenanceService")
public class MaintenanceServiceConsumableMgd extends ServiceMgd {
    @BsonProperty("complexityModifier")
    private double complexityModifier;

    @BsonProperty("consumablePrice")
    private int price;
    @BsonProperty("consumableQuantity")
    private int quantity;

    @BsonCreator
    public MaintenanceServiceConsumableMgd(
            @BsonProperty("id") long id,
            @BsonProperty("basePrice") int basePrice,
            @BsonProperty("name") String name,
            @BsonProperty("description") String description,
            @BsonProperty("complexityModifier") double complexityModifier,

            @BsonProperty("consumablePrice") int price,
            @BsonProperty("consumableQuantity") int quantity
    ) {
        super(id, basePrice, name, description);
        this.complexityModifier = complexityModifier;
        this.price = price;
        this.quantity = quantity;
    }

    public double getComplexityModifier() {
        return complexityModifier;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
