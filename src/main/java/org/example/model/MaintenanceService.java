package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Access(AccessType.FIELD)
@DiscriminatorValue("maintenanceService")
public class MaintenanceService extends Service {
    @Column(name = "complexityModifier")
    private double complexityModifier;

    @Embedded
    @AttributeOverride(name = "price", column = @Column(name = "consumablePrice"))
    @AttributeOverride(name = "quantity", column = @Column(name = "consumableQuantity"))
    @NotNull
    private Consumable consumable;
}
