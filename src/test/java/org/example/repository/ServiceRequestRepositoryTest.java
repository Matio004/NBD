import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.model.Client;
import org.example.model.Service;
import org.example.model.ServiceRequest;
import org.example.repository.ServiceRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;


import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class ServiceRequestRepositoryTest {
    /*private static ServiceRequestRepository serviceRequestRepository;
    private static EntityManager em;

    //@Container
    private static PostgreSQLContainer<?> postgreSQLContainer =
            new PostgreSQLContainer<>(DockerImageName.parse("postgres:18"))
                    .withDatabaseName("nbddb")
                    .withUsername("nbd")
                    .withPassword("nbdpassword");
    @BeforeEach
    void init() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        em = emf.createEntityManager();
        serviceRequestRepository = new ServiceRequestRepository(em);
    }

    @Test
    void testBusinessLogic() {
        ServiceRequest serviceRequest = new ServiceRequest(
                LocalDateTime.now(), em.find(Client.class, 100),
                em.find(Service.class, 100)
        );
        // Można dodać nowe zlecenie jeśli klient ma mniej niż 5
        assertTrue(serviceRequestRepository.create(serviceRequest));
        assertEquals(2, serviceRequestRepository.read(1).getClient().getCountRequests());

        ServiceRequest serviceRequest1 = new ServiceRequest(
                LocalDateTime.now(), em.find(Client.class, 101),
                em.find(Service.class, 100)
        );
        // Nie można dodać nowego zlecenia jeżeli klient ma już 5
        assertFalse(serviceRequestRepository.create(serviceRequest1));
        assertNull(serviceRequestRepository.read(2));
    }

    @Test
    void testEndServiceRequest() {
        assertNull(em.find(ServiceRequest.class, 100).getEndTime());
        assertEquals(1, em.find(Client.class, 100).getCountRequests());
        serviceRequestRepository.endRequest(100);


        assertNotNull(em.find(ServiceRequest.class, 100).getEndTime());
        assertEquals(0, em.find(Client.class, 100).getCountRequests());

    }*/
}
