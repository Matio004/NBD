package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Access(AccessType.FIELD)
@DiscriminatorValue("maintenanceService")
public class MaintenanceService extends Service {
    @Column(name = "ComplexityModifier")
    private double complexityModifier;

    @Embedded
    @AttributeOverride(name = "price", column = @Column(name = "ConsumablePrice"))
    @AttributeOverride(name = "quantity", column = @Column(name = "ConsumableQuantity"))
    @NotNull
    private Consumable consumable;
}
