package org.example;

import com.datastax.oss.driver.api.core.CqlSession;
import org.example.manager.ClientManager;
import org.example.manager.ServiceManager;
import org.example.manager.ServiceRequestManager;

import java.net.InetSocketAddress;


public class Config implements AutoCloseable {
    public static final String KEY_SPACE = "computer_service";

    private static CqlSession session;

    private final ClientManager clientManager;
    private final ServiceManager serviceManager;
    private final ServiceRequestManager serviceRequestManager;

    public Config() {
        session = CqlSession.builder()
                .addContactPoint(new InetSocketAddress("localhost", 9042))
                .addContactPoint(new InetSocketAddress("localhost", 9043))
                .withLocalDatacenter("dc1")
                .withAuthCredentials("cassandra", "cassandrapassword")
                .build();

        session.execute(
                "CREATE KEYSPACE IF NOT EXISTS " + KEY_SPACE +
                        " WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 2};"
        );

        session.execute("USE " + KEY_SPACE);

        // Create client
        session.execute("""
                CREATE TABLE IF NOT EXISTS client (
                    id  uuid PRIMARY KEY,
                    first_name text,
                    last_name text,
                    email text,
                    phone_number text,
                    count_requests int
                )
                """);

        session.execute("""
                CREATE TABLE IF NOT EXISTS service (
                    id  uuid PRIMARY KEY,
                    base_price int,
                    name text,
                    description text,
                    discriminator text,
                    complexity_modifier double,
                    consumable_price int,
                    consumable_quantity int,
                    component_name text,
                    component_price double
                )
                """);

        session.execute("""
                CREATE TABLE IF NOT EXISTS service_request (
                    id  uuid PRIMARY KEY,
                    begin_time timestamp,
                    end_time timestamp,
                    client_id  uuid,
                    service_id  uuid,
                    active_requests int
                )
                """);

        session.execute("""
                CREATE TABLE IF NOT EXISTS service_request_by_client (
                    id  uuid,
                    begin_time timestamp,
                    end_time timestamp,
                    client_id  uuid,
                    service_id  uuid,
                    active_requests int,
                    PRIMARY KEY ((client_id), active_requests, id)
                ) WITH CLUSTERING ORDER BY (active_requests DESC, id ASC)
                """);

        session.execute("""
                CREATE TABLE IF NOT EXISTS service_request_by_service (
                    id  uuid,
                    begin_time timestamp,
                    end_time timestamp,
                    client_id  uuid,
                    service_id  uuid,
                    PRIMARY KEY ((service_id), id)
                ) WITH CLUSTERING ORDER BY (id ASC)
                """);

        ProjectMapper projectMapper = new ProjectMapperBuilder(session).build();

        clientManager = new ClientManager(projectMapper);
        serviceManager = new ServiceManager(projectMapper);
        serviceRequestManager = new ServiceRequestManager(projectMapper);
    }

    public ClientManager getClientManager() {
        return clientManager;
    }

    public ServiceManager getServiceManager() {
        return serviceManager;
    }

    public ServiceRequestManager getServiceRequestManager() {
        return serviceRequestManager;
    }

    @Override
    public void close() {
        session.close();
    }
}
