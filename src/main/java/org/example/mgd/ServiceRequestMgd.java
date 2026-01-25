package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;


import java.util.Date;
import java.util.StringJoiner;

public class ServiceRequestMgd {
    @BsonProperty("id")
    private long id;

    @BsonProperty("beginTime")
    private Date beginTime;

    @BsonProperty("endTime")
    private Date endTime;

    @BsonProperty("client")
    private ClientMgd client;

    @BsonProperty("service")
    private ServiceMgd service;


    @BsonCreator
    public ServiceRequestMgd(
            @BsonProperty("id") long id,
            @BsonProperty("beginTime") Date beginTime,
            @BsonProperty("endTime") Date endTime,
            @BsonProperty("client") ClientMgd client,
            @BsonProperty("service") ServiceMgd service
    ) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.client = client;
        this.service = service;
    }

    public ServiceRequestMgd(
            @BsonProperty("id") long id,
            @BsonProperty("beginTime") Date beginTime,
            @BsonProperty("client") ClientMgd client,
            @BsonProperty("service") ServiceMgd service
    ) {
        this.id = id;
        this.beginTime = beginTime;
        this.client = client;
        this.service = service;
    }

    public ServiceRequestMgd() {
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

    public ClientMgd getClient() {
        return client;
    }

    public ServiceMgd getService() {
        return service;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", ServiceRequestMgd.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("beginTime=" + beginTime)
                .add("endTime=" + endTime)
                .add("client=" + client)
                .add("service=" + service)
                .toString();
    }
}
