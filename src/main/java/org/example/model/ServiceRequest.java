package org.example.model;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.StringJoiner;


public class ServiceRequest {

    private long id;

    private Date beginTime;

    private Date endTime;

    private Client client;

    private Service service;

    public long getId() {
        return id;
    }

    public Date getBeginTime() {
        return beginTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public Client getClient() {
        return client;
    }

    public Service getService() {
        return service;
    }

    public void endService(Date time) {
        endTime = time;
    }

    public ServiceRequest() {

    }

    public ServiceRequest(Date beginTime, Client client, Service service) {
        this.beginTime = beginTime;
        this.client = client;
        this.service = service;
    }

    public ServiceRequest(long id, Date beginTime, Date endTime, Client client, Service service) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.client = client;
        this.service = service;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", ServiceRequest.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("beginTime=" + beginTime)
                .add("endTime=" + endTime)
                .add("client=" + client)
                .add("service=" + service)
                .toString();
    }
}