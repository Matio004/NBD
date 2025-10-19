package org.example.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type")
@Table(name = "Service")
@Access(AccessType.FIELD)
public abstract class Service extends AbstractEntity {
    @Id
    @Column(name = "serviceId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "basePrice")
    private int basePrice;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @OneToMany(
            mappedBy = "service",
            fetch = FetchType.LAZY
    )
    private List<ServiceRequest> serviceRequests;
}
