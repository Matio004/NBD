package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "_class", value = "componentService")
public class ComponentServiceMgd extends ServiceMgd {

    @BsonProperty("componentName")
    private String componentName;
    @BsonProperty("componentPrice")
    private double componentPrice;

    public ComponentServiceMgd() {
        super();
    }

    @BsonCreator
    public ComponentServiceMgd(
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
