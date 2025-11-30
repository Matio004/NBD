package org.example.repository;

import jakarta.json.bind.Jsonb;
import org.example.redis.ServiceRequestRedis;
import redis.clients.jedis.JedisPooled;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.ArrayList;
import java.util.List;

public class ServiceRequestRedisRepository extends RedisRepository<ServiceRequestRedis> {
    private JedisPooled pool = getPool();
    private Jsonb jsonb = getJsonb();

    private final String prefix = "serviceRequest:";

    @Override
    public boolean create(ServiceRequestRedis object) {
        try {
            pool.set(prefix + object.getId(), jsonb.toJson(object));
            return true;
        } catch (JedisConnectionException e) {
            return false;
        }
    }

    @Override
    public ServiceRequestRedis read(long key) throws JedisConnectionException {
        return jsonb.fromJson(pool.get(prefix + key), ServiceRequestRedis.class);
    }

    @Override
    public boolean update(ServiceRequestRedis object) {
        try {
            pool.set(prefix + object.getId(), jsonb.toJson(object));
            return true;
        } catch (JedisConnectionException e) {
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            pool.del(prefix + id);
            return true;
        } catch (JedisConnectionException e) {
            return false;
        }
    }

    @Override
    public List<ServiceRequestRedis> findAll() throws JedisConnectionException {
        List<ServiceRequestRedis> requests = new ArrayList<>();

        for (String key: pool.keys(prefix + "*")) {
            requests.add(jsonb.fromJson(pool.get(key), ServiceRequestRedis.class));
        }
        return requests;
    }
}
