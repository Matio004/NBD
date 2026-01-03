package org.example.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import org.example.model.ServiceRequest;
import org.example.model.ServiceRequestByClient;
import org.example.model.ServiceRequestByService;

import java.util.UUID;

@Dao
public interface ServiceRequestDao {
    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void create(ServiceRequest serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void create(ServiceRequestByClient serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void create(ServiceRequestByService serviceRequest);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    ServiceRequest findServiceRequestByUUID(UUID id);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    PagingIterable<ServiceRequestByClient> findServiceRequestByClient(UUID clientId);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    PagingIterable<ServiceRequestByService> findServiceRequestByService(UUID service_id);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    PagingIterable<ServiceRequest> findAllServiceRequest();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(ServiceRequest serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(ServiceRequestByClient serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(ServiceRequestByService serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(ServiceRequest serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(ServiceRequestByClient serviceRequest);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(ServiceRequestByService serviceRequest);
}
