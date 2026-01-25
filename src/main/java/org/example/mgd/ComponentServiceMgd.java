package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.util.StringJoiner;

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

    @Override
    public String toString() {
        return new StringJoiner(", ", ComponentServiceMgd.class.getSimpleName() + "[", "]")
                .add("componentName='" + componentName + "'")
                .add("componentPrice=" + componentPrice)
                .add(super.toString())
                .toString();
    }
}
