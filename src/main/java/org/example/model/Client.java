package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Client")
@Access(AccessType.FIELD)
public abstract class Client extends AbstractEntity {
    @Id
    @Column(name = "Id")
    @SequenceGenerator(initialValue = 10, name = "serviceIdSequence")
    @GeneratedValue(generator = "serviceIdSequence")
    private long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String phoneNumber;
    /*
    @Column(nullable = false)
    private boolean archive;
     */

    /*
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceRequest> serviceRequestList;
    */

}
