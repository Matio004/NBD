package org.example.repository;

import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public class ServiceRepositoryTest {
    /*private static ServiceRepository serviceRepository;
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
    }*/

}
