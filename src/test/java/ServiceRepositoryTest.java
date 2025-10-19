import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.model.ComponentService;
import org.example.repository.ServiceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class ServiceRepositoryTest {
    private static ServiceRepository serviceRepository;
    private static EntityManager em;

    @Container
    private static PostgreSQLContainer<?> postgreSQLContainer =
            new PostgreSQLContainer<>(DockerImageName.parse("postgres:18"))
                    .withDatabaseName("nbddb")
                    .withUsername("nbd")
                    .withPassword("nbdpassword");
    @BeforeEach
    void init() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        em = emf.createEntityManager();
        serviceRepository = new ServiceRepository(em);
    }

    @Test
    void testConnection() {
        assertNotNull(serviceRepository.read(100));

        System.out.println(serviceRepository.read(100) instanceof ComponentService);
    }

}
