package org.example.model;


import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import org.example.Config;

import java.util.UUID;

@Entity(defaultKeyspace = Config.KEY_SPACE)
@CqlName("service")
public class MaintenanceService extends Service {
    private double complexityModifier;

    private int consumablePrice;
    private int consumableQuantity;

    public MaintenanceService() {
    }

    public MaintenanceService(UUID id, int basePrice, String name, String description, double complexityModifier, int consumablePrice, int consumableQuantity) {
        super(id, basePrice, name, description, "maintenance");
        this.complexityModifier = complexityModifier;
        this.consumablePrice = consumablePrice;
        this.consumableQuantity = consumableQuantity;
    }

    public void setComplexityModifier(double complexityModifier) {
        this.complexityModifier = complexityModifier;
    }

    public int getConsumablePrice() {
        return consumablePrice;
    }

    public void setConsumablePrice(int consumablePrice) {
        this.consumablePrice = consumablePrice;
    }

    public int getConsumableQuantity() {
        return consumableQuantity;
    }

    public void setConsumableQuantity(int consumableQuantity) {
        this.consumableQuantity = consumableQuantity;
    }

    public double getComplexityModifier() {
        return complexityModifier;
    }


}
