package org.example;

import org.example.mgd.ClientMgd;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.mgd.ServiceRequestMgd;
import org.example.repository.ClientRepository;
import org.example.repository.ServiceRepository;
import org.example.repository.ServiceRequestRedisRepository;
import org.example.repository.ServiceRequestRepositoryCacheDecorator;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

import java.util.Date;
import java.util.concurrent.TimeUnit;


@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(1)
@Warmup(iterations = 2)
@Measurement(iterations = 10)
public class CacheBenchmark {
    private ServiceRequestRepositoryCacheDecorator repository;
    private ServiceRequestRedisRepository redisRepository;

    private final long ID = 0;
    private final long MISSING_ID = 1;

    @Setup(Level.Trial)
    public void setup() throws Exception {
        ClientMgd testClient = new ClientMgd(
                0,
                "Wiktor",
                "Kowalski",
                "wk@wp.pl",
                "123456789",
                0
        );

        ServiceMgd testService = new ComponentServiceMgd(
                0,
                15,
                "Wymiana CPU",
                "Wymiana procesora",
                "Ryzen 5 3600X",
                1400
        );

        ServiceRequestMgd requestMgd0 = new ServiceRequestMgd(
                0,
                new Date(),
                null,
                testClient,
                testService
        );

        ServiceRequestMgd requestMgd1 = new ServiceRequestMgd(
                1,
                new Date(),
                null,
                testClient,
                testService
        );

        try(ClientRepository repository = new ClientRepository()) {
            repository.create(testClient);
        }
        try(ServiceRepository repository = new ServiceRepository()) {
            repository.create(testService);
        }

        repository = new ServiceRequestRepositoryCacheDecorator();
        redisRepository = new ServiceRequestRedisRepository();

        repository.create(requestMgd0);
        repository.create(requestMgd1);

        redisRepository.delete(MISSING_ID);
    }

    @TearDown(Level.Trial)
    public void tearDown() throws Exception {
        try(ClientRepository repository = new ClientRepository()) {
            repository.delete(0);
        }
        try(ServiceRepository repository = new ServiceRepository()) {
            repository.delete(0);
        }

        redisRepository.delete(MISSING_ID);

        repository.close();
        redisRepository.close();
    }

    @Benchmark
    public void cacheHits(Blackhole bh) {
        bh.consume(repository.read(ID));
    }

    @Benchmark
    public void cacheMiss(Blackhole bh) {
        bh.consume(repository.read(MISSING_ID));
    }
}
