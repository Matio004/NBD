package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;

public class MaintenanceService extends Service {
    private double complexityModifier;

    private Consumable consumable;

    public MaintenanceService(long id, int basePrice, String name, String description, double complexityModifier, Consumable consumable) {
        super(id, basePrice, name, description);
        this.complexityModifier = complexityModifier;
        this.consumable = consumable;
    }

    public double getComplexityModifier() {
        return complexityModifier;
    }

    public Consumable getConsumable() {
        return consumable;
    }
}
