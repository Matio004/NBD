package org.example.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import org.example.model.Client;

import java.util.UUID;

@Dao
public interface ClientDao {
    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void create(Client client);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    Client findClientByUUID(UUID id);

    @StatementAttributes(consistencyLevel = "ONE")
    @Select
    PagingIterable<Client> findAllClients();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(Client client);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(Client client);
}
