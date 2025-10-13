package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ServiceRequest")
@Access(AccessType.FIELD)
public abstract class ServiceRequest  {
    @Id
    @Column(name = "Id")
    @SequenceGenerator(initialValue = 10, name = "serviceIdSequence")
    @GeneratedValue(generator = "serviceIdSequence")
    private long id;

    @Column(nullable = false)
    private LocalDateTime beginTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @OneToMany(fetch = FetchType.LAZY)
    @NotNull
    @JoinColumn(name = "clientId", nullable = false)
    private List<Client> client;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @NotNull
    @JoinColumn(name = "serviceId")
    private Service service;

}