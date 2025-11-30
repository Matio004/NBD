package org.example.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

import java.util.Date;

public class ServiceRequestRedis {
    @JsonbProperty("id")
    private long id;

    @JsonbProperty("beginTime")
    private Date beginTime;

    @JsonbProperty("endTime")
    private Date endTime;

    @JsonbProperty("client")
    private ClientRedis client;

    @JsonbProperty("service")
    private ServiceRedis service;


    @JsonbCreator
    public ServiceRequestRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("beginTime") Date beginTime,
            @JsonbProperty("endTime") Date endTime,
            @JsonbProperty("client") ClientRedis client,
            @JsonbProperty("service") ServiceRedis service
    ) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.client = client;
        this.service = service;
    }

    public ServiceRequestRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("beginTime") Date beginTime,
            @JsonbProperty("client") ClientRedis client,
            @JsonbProperty("service") ServiceRedis service
    ) {
        this.id = id;
        this.beginTime = beginTime;
        this.client = client;
        this.service = service;
    }

    public long getId() {
        return id;
    }

    public Date getBeginTime() {
        return beginTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public ClientRedis getClient() {
        return client;
    }

    public ServiceRedis getService() {
        return service;
    }
}
