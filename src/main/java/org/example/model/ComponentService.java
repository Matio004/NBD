package org.example.model;

import jakarta.persistence.*;

@Entity
@Access(AccessType.FIELD)
@DiscriminatorValue("componentService")
public abstract class ComponentService extends Service {
    @Embedded
    @AttributeOverride(name = "name", column = @Column(name = "ComponentName"))
    @AttributeOverride(name = "price", column = @Column(name = "ComponentPrice"))
    private Component component;
}
