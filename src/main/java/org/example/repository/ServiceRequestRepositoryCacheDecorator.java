package org.example.repository;

import org.example.mapper.ServiceRequestMapper;
import org.example.mgd.ServiceRequestMgd;
import org.example.redis.ServiceRequestRedis;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.ArrayList;
import java.util.List;


public class ServiceRequestRepositoryCacheDecorator extends ServiceRequestRepository {
    private ServiceRequestRepository mongoRepository = new ServiceRequestRepository();
    private ServiceRequestRedisRepository cache = new ServiceRequestRedisRepository();

    @Override
    public boolean create(ServiceRequestMgd object) {
        boolean result = mongoRepository.create(object);
        if (result) {
            cache.create(ServiceRequestMapper.redisFromMongo(object));
        }
        return result;
    }

    @Override
    public ServiceRequestMgd read(long key) {
        try {
            return ServiceRequestMapper.mongoFromRedis(cache.read(key));
        } catch (JedisConnectionException | NullPointerException _) {
            return mongoRepository.read(key);
        }
    }

    @Override
    public boolean update(ServiceRequestMgd object) {
        boolean result = mongoRepository.update(object);
        if (result) {
            cache.update(ServiceRequestMapper.redisFromMongo(object));
        }
        return result;
    }

    @Override
    public boolean delete(long id) {
        boolean result = mongoRepository.delete(id);
        if (result) {
            cache.delete(id);
        }
        return result;
    }

    @Override
    public List<ServiceRequestMgd> findAll() {
        try {
            List<ServiceRequestMgd> requests = new ArrayList<>();
            for (ServiceRequestRedis request: cache.findAll()) {
                requests.add(ServiceRequestMapper.mongoFromRedis(request));
            }
            return requests;
        } catch (JedisConnectionException | NullPointerException _) {
            return mongoRepository.findAll();
        }
    }

    @Override
    public void close() throws Exception {
        super.close();
        mongoRepository.close();
        cache.close();
    }
}
