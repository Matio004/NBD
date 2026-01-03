package org.example.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import org.example.model.ComponentService;
import org.example.model.MaintenanceService;
import org.example.model.Service;
import org.example.quary_providers.ServiceQueryProvider;

import java.util.UUID;

@Dao
public interface ServiceDao {
    @StatementAttributes(consistencyLevel = "QUORUM")
    @QueryProvider(providerClass = ServiceQueryProvider.class,
            entityHelpers = {MaintenanceService.class, ComponentService.class})
    void create(Service service);

    @StatementAttributes(consistencyLevel = "ONE")
    @QueryProvider(providerClass = ServiceQueryProvider.class,
            entityHelpers = {MaintenanceService.class, ComponentService.class})
    Service findServiceByUUID(UUID id);

    @StatementAttributes(consistencyLevel = "ONE")
    @QueryProvider(providerClass = ServiceQueryProvider.class,
            entityHelpers = {MaintenanceService.class, ComponentService.class})
    PagingIterable<Service> findAllServices();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(Service service);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(Service service);
}
