package org.example.model;

import jakarta.persistence.*;

@Entity
@Access(AccessType.FIELD)
@DiscriminatorValue("componentService")
public class ComponentService extends Service {
    @Embedded
    @AttributeOverride(name = "name", column = @Column(name = "componentName"))
    @AttributeOverride(name = "price", column = @Column(name = "componentPrice"))
    private Component component;
}
