package org.example.model;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type")
@Table(name = "Service")
@Access(AccessType.FIELD)
public abstract class Service extends AbstractEntity {
    @Id
    @Column(name = "Id")
    @SequenceGenerator(initialValue = 0, name = "serviceIdSequence")
    @GeneratedValue(generator = "serviceIdSequence")
    private long id;

    @Column(name = "BasePrice")
    private int basePrice;

    @Column(name = "Name")
    private String name;

    @Column(name = "Description")
    private String description;
}
