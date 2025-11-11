package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.codecs.pojo.annotations.BsonCreator;

import java.time.LocalDateTime;

public class ServiceRequestMgd {

    @BsonProperty("id")
    private long id;

    @BsonProperty("beginTime")
    private LocalDateTime beginTime;

    @BsonProperty("endTime")
    private LocalDateTime endTime;

    @BsonProperty("client")
    private long client;

    @BsonProperty("service")
    private long service;

    @BsonCreator
    public ServiceRequestMgd(
            @BsonProperty("id") long id,
            @BsonProperty("beginTime") LocalDateTime beginTime,
            @BsonProperty("endTime") LocalDateTime endTime,
            @BsonProperty("client") long client,
            @BsonProperty("service") long service
    ) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.client = client;
        this.service = service;
    }

    public long getId() {
        return id;
    }

    public LocalDateTime getBeginTime() {
        return beginTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public long getClient() {
        return client;
    }

    public long getService() {
        return service;
    }
}
