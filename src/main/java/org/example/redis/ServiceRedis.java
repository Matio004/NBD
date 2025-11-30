package org.example.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbTypeInfo;
import jakarta.json.bind.annotation.JsonbSubtype;

@JsonbTypeInfo({
        @JsonbSubtype(alias = "componentService", type = ComponentServiceRedis.class),
        @JsonbSubtype(alias = "maintenanceService", type = MaintenanceServiceRedis.class)
})
public abstract class ServiceRedis {
    @JsonbProperty("id")
    private long id;

    @JsonbProperty("basePrice")
    private int basePrice;

    @JsonbProperty("name")
    private String name;

    @JsonbProperty("description")
    private String description;

    public ServiceRedis() {
    }

    @JsonbCreator
    public ServiceRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("basePrice") int basePrice,
            @JsonbProperty("name") String name,
            @JsonbProperty("description") String description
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
