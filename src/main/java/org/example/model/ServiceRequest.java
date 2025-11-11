package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;


public class ServiceRequest extends AbstractEntity {

    private long id;

    private LocalDateTime beginTime;

    private LocalDateTime endTime;

    private Client client;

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