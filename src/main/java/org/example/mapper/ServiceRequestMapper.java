package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ServiceRequestMgd;
import org.example.model.ServiceRequest;
import org.example.redis.ServiceRequestRedis;

import java.util.Date;

public class ServiceRequestMapper {
    private static final String ID = "id";
    private static final String BEGIN_TIME = "beginTime";
    private static final String END_TIME = "endTime";
    private static final String CLIENT = "client";
    private static final String SERVICE = "service";

    public static ServiceRequest serviceRequestFromMongo(ServiceRequestMgd serviceRequestMgd) {

        return new ServiceRequest(
                serviceRequestMgd.getId(),
                serviceRequestMgd.getBeginTime(),
                serviceRequestMgd.getEndTime(),
                ClientMapper.clientFromMongo(serviceRequestMgd.getClient()),
                ServiceMapper.serviceFromMongo(serviceRequestMgd.getService())
        );
    }
    public static ServiceRequestMgd mongoFromServiceRequest(ServiceRequest request) {
        return new ServiceRequestMgd(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                ClientMapper.mongoFromClient(request.getClient()),
                ServiceMapper.mongoFromService(request.getService())
        );
    }

    public static ServiceRequestMgd documentToMgd(Document document) {
        return new ServiceRequestMgd(
                document.get(ID, Long.class),
                document.get(BEGIN_TIME, Date.class),
                document.get(END_TIME, Date.class),
                ClientMapper.documentToMgd((Document) document.get(CLIENT)),
                ServiceMapper.documentToMgd((Document) document.get(SERVICE))
        );
    }

    public static Document mgdToDocument(ServiceRequestMgd request) {
        if (request == null) return null;
        return new Document("id", request.getId())
                .append("beginTime", request.getBeginTime())
                .append("endTime", request.getEndTime())
                .append("client", ClientMapper.mgdToDocument(request.getClient()))
                .append("service", ServiceMapper.mgdToDocument(request.getService()));
    }

    public static ServiceRequestRedis redisFromMongo(ServiceRequestMgd request) {
        return new ServiceRequestRedis(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                ClientMapper.redisFromMongo(request.getClient()),
                ServiceMapper.redisFromMongo(request.getService())
        );
    }

    public static ServiceRequestMgd mongoFromRedis(ServiceRequestRedis request) {
        return new ServiceRequestMgd(
                request.getId(),
                request.getBeginTime(),
                request.getEndTime(),
                ClientMapper.mongoFromRedis(request.getClient()),
                ServiceMapper.mongoFromRedis(request.getService())
        );
    }
}
