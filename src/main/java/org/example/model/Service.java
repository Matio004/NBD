package org.example.model;

import jakarta.persistence.*;

import java.util.List;

public abstract class Service {
    private long id;

    private int basePrice;

    private String name;

    private String description;

    public Service(long id, int basePrice, String name, String description) {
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
