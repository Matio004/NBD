package org.example.model;

import com.datastax.oss.driver.api.mapper.annotations.ClusteringColumn;
import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PartitionKey;
import org.example.Config;

import java.time.Instant;
import java.util.UUID;

@Entity(defaultKeyspace = Config.KEY_SPACE)
@CqlName("service_request_by_service")
public class ServiceRequestByService {
    @ClusteringColumn(1)
    private UUID id;

    @CqlName("begin_time")
    private Instant beginTime;

    @CqlName("end_time")
    private Instant endTime;

    @CqlName("client_id")
    private UUID clientId;

    @PartitionKey
    private UUID serviceId;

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

    public ServiceRequestByService() {

    }

    public ServiceRequestByService(Instant beginTime, UUID clientId, UUID serviceId) {
        this.beginTime = beginTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
    }

    public ServiceRequestByService(UUID id, Instant beginTime, Instant endTime, UUID clientId, UUID serviceId) {
        this.id = id;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.clientId = clientId;
        this.serviceId = serviceId;
    }

    @Override
    public String toString() {
        return "ServiceRequest{" +
                "id=" + id +
                ", beginTime=" + beginTime +
                ", endTime=" + endTime +
                '}';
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