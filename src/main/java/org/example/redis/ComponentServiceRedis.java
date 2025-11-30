package org.example.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class ComponentServiceRedis extends ServiceRedis {

    @JsonbProperty("componentName")
    private String componentName;
    @JsonbProperty("componentPrice")
    private double componentPrice;

    public ComponentServiceRedis() {
        super();
    }

    @JsonbCreator
    public ComponentServiceRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("basePrice") int basePrice,
            @JsonbProperty("name") String name,
            @JsonbProperty("description") String description,
            @JsonbProperty("componentName") String componentName,
            @JsonbProperty("componentPrice") double componentPrice
    ) {
        super(id, basePrice, name, description);
        this.componentName = componentName;
        this.componentPrice = componentPrice;
    }

    public String getComponentName() {
        return componentName;
    }

    public double getComponentPrice() {
        return componentPrice;
    }

}
