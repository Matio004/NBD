package org.example.model;

import com.datastax.oss.driver.api.mapper.annotations.ClusteringColumn;
import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PartitionKey;
import org.example.Config;

import java.time.Instant;
import java.util.UUID;

@Entity(defaultKeyspace = Config.KEY_SPACE)
@CqlName("service_request_by_client")
public class ServiceRequestByClient {
    @ClusteringColumn(2)
    private UUID id;

    private Instant beginTime;

    private Instant endTime;

    @PartitionKey
    private UUID clientId;

    private UUID serviceId;

    @ClusteringColumn(1)
    private int activeRequests;

    public UUID getId() {
        return id;
    }

    public Instant getBeginTime() {
        return beginTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public UUID getClientId() {
        return clientId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public void endService(Instant time) {
        endTime = time;
    }

    public ServiceRequestByClient() {

    }

    public ServiceRequestByClient(Instant beginTime, UUID clientId, UUID serviceId) {
        this.beginTime = beginTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
    }

    public ServiceRequestByClient(UUID id, Instant beginTime, Instant endTime, UUID clientId, UUID serviceId) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
    }

    public ServiceRequestByClient(UUID id, Instant beginTime, Instant endTime, UUID clientId, UUID serviceId, int activeRequests) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.activeRequests = activeRequests;
    }

    public ServiceRequestByClient(UUID id, Instant beginTime, UUID clientId, UUID serviceId, int activeRequests) {
        this.id = id;
        this.beginTime = beginTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.activeRequests = activeRequests;
    }

    @Override
    public String toString() {
        return "ServiceRequestByClient{" +
                "id=" + id +
                ", beginTime=" + beginTime +
                ", endTime=" + endTime +
                ", clientId=" + clientId +
                ", serviceId=" + serviceId +
                ", activeRequests=" + activeRequests +
                '}';
    }

    public int getActiveRequests() {
        return activeRequests;
    }

    public void setActiveRequests(int activeRequests) {
        this.activeRequests = activeRequests;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBeginTime(Instant beginTime) {
        this.beginTime = beginTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }

    public void setClientId(UUID clientId) {
        this.clientId = clientId;
    }

    public void setServiceId(UUID serviceId) {
        this.serviceId = serviceId;
    }
}