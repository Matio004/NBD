package org.example.model;


import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import org.example.Config;

import java.util.UUID;

@Entity(defaultKeyspace = Config.KEY_SPACE)
@CqlName("service")
public class ComponentService extends Service {
    private String componentName;
    private double componentPrice;

    public ComponentService() {
    }

    public ComponentService(UUID id, int basePrice, String name, String description, String componentName, double componentPrice) {
        super(id, basePrice, name, description, "component");
        this.componentName = componentName;
        this.componentPrice = componentPrice;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public double getComponentPrice() {
        return componentPrice;
    }

    public void setComponentPrice(double componentPrice) {
        this.componentPrice = componentPrice;
    }
}
