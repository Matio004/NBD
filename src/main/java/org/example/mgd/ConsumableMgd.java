package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class ConsumableMgd {
    @BsonProperty("consumablePrice")
    private int price;
    @BsonProperty("consumableQuantity")
    private int quantity;

    @BsonCreator
    public ConsumableMgd(
            @BsonProperty("consumablePrice") int price,
            @BsonProperty("consumableQuantity") int quantity
    ) {
        this.price = price;
        this.quantity = quantity;
    }
}
