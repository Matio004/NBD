package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.util.Date;
import java.util.StringJoiner;

public class AnalyticsRecordMdg {
    @BsonProperty("request")
    private ServiceRequestMgd request;
    @BsonProperty("servicePointName")
    private String servicePointName;
    @BsonProperty("processedAt")
    private java.util.Date processedAt;

    @BsonCreator
    public AnalyticsRecordMdg(
            @BsonProperty("request") ServiceRequestMgd request,
            @BsonProperty("servicePointName") String servicePointName
    ) {
        this.request = request;
        this.servicePointName = servicePointName;
        this.processedAt = new java.util.Date();
    }

    public ServiceRequestMgd getRequest() {
        return request;
    }

    public void setRequest(ServiceRequestMgd request) {
        this.request = request;
    }

    public String getServicePointName() {
        return servicePointName;
    }

    public void setServicePointName(String servicePointName) {
        this.servicePointName = servicePointName;
    }

    public Date getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(Date processedAt) {
        this.processedAt = processedAt;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", AnalyticsRecordMdg.class.getSimpleName() + "[", "]")
                .add("request=" + request)
                .add("servicePointName='" + servicePointName + "'")
                .add("processedAt=" + processedAt)
                .toString();
    }
}
