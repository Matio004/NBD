package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "_class", value = "componentService")
public class ComponentServiceComponentMgd extends ServiceMgd {
    @BsonProperty("componentName")
    private String componentName;
    @BsonProperty("componentPrice")
    private double componentPrice;

    public ComponentServiceComponentMgd(
            @BsonProperty("id") long id,
            @BsonProperty("basePrice") int basePrice,
            @BsonProperty("name") String name,
            @BsonProperty("description") String description,
            @BsonProperty("componentName") String componentName,
            @BsonProperty("componentPrice") double componentPrice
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
