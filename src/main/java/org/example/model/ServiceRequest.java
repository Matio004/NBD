package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "ServiceRequest")
@Access(AccessType.FIELD)
public class ServiceRequest extends AbstractEntity {
    @Id
    @Column(name = "serviceRequestId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "beginTime")
    private LocalDateTime beginTime;

    @Column(name = "endTime")
    private LocalDateTime endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull
    @JoinColumn(name = "clientid")
    private Client client;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @NotNull
    @JoinColumn(name = "serviceId")
    private Service service;

    public long getId() {
        return id;
    }

    public LocalDateTime getBeginTime() {
        return beginTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Client getClient() {
        return client;
    }

    public Service getService() {
        return service;
    }

    public void endService(LocalDateTime time) {
        endTime = time;
    }

    public ServiceRequest() {

    }

    public ServiceRequest(LocalDateTime beginTime, Client client, Service service) {
        this.beginTime = beginTime;
        this.client = client;
        this.service = service;
    }

    @Override
    public String toString() {
        return "ServiceRequest{" +
                "id=" + id +
                ", beginTime=" + beginTime +
                ", endTime=" + endTime +
                '}';
    }
}