package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;


public class ComponentMgd {
    @BsonProperty("componentName")
    private String name;
    @BsonProperty("componentPrice")
    private double price;

    @BsonCreator
    public ComponentMgd(
            @BsonProperty("componentName") String name,
            @BsonProperty("componentPrice") double price) {
        this.name = name;
        this.price = price;
    }
}
