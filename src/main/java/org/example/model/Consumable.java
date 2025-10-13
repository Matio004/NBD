package org.example.model;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
@Access(AccessType.FIELD)
public class Consumable implements Serializable {
    private int price;
    private int quantity;
}
