
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.model.Client;
import org.example.repository.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class ClientRepositoryTest {
    private static ClientRepository clientRepository;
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
        clientRepository = new ClientRepository(em);
    }

    @Test
    void testConnection() {
        assertNotNull(clientRepository.read(100));
    }

    @Test
    void testCreate() {
        Client client = new Client("John", "Doe", "john@doe.com", "123456780");
        Client client1 = new Client("John", "Doe", "john@doe.com", "123456780");
        assertTrue(clientRepository.create(client));
        assertFalse(clientRepository.create(client1));
    }


}
