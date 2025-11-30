package org.example.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class MaintenanceServiceRedis extends ServiceRedis {
    @JsonbProperty("complexityModifier")
    private double complexityModifier;

    @JsonbProperty("consumablePrice")
    private int price;
    @JsonbProperty("consumableQuantity")
    private int quantity;

    public MaintenanceServiceRedis() {
        super();
    }

    @JsonbCreator
    public MaintenanceServiceRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("basePrice") int basePrice,
            @JsonbProperty("name") String name,
            @JsonbProperty("description") String description,
            @JsonbProperty("complexityModifier") double complexityModifier,

            @JsonbProperty("consumablePrice") int price,
            @JsonbProperty("consumableQuantity") int quantity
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
