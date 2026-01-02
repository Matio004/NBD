package org.example.model;

import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PartitionKey;
import org.example.Config;

import java.util.UUID;

@Entity(defaultKeyspace = Config.KEY_SPACE)
@CqlName("service")
public class Service {
    @PartitionKey
    private UUID id;

    private int basePrice;

    private String name;

    private String description;

    private String discriminator;

    public Service() {
    }

    public Service(UUID id, int basePrice, String name, String description, String discriminator) {
        this.id = id;
        this.basePrice = basePrice;
        this.name = name;
        this.description = description;
        this.discriminator = discriminator;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDiscriminator() {
        return discriminator;
    }

    public void setDiscriminator(String discriminator) {
        this.discriminator = discriminator;
    }
}
