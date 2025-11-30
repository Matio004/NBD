package org.example.repository;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import redis.clients.jedis.*;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public abstract class RedisRepository<T> implements Repository<T> {
    private static JedisPooled pool;
    private static Jsonb jsonb = JsonbBuilder.create();
    private static String host;
    private static int port;

    static {
        ResourceBundle resourceBundle = ResourceBundle.getBundle("redis");
        try {
            host = resourceBundle.getString("host");
        } catch (NullPointerException | MissingResourceException | ClassCastException _) {
            host = "localhost";
        }

        try {
            port = Integer.parseInt(resourceBundle.getString("port"));
        } catch (NumberFormatException | NullPointerException | MissingResourceException | ClassCastException _) {
            port = 6379;
        }
    }

    public void initConnection() {
        JedisClientConfig clientConfig = DefaultJedisClientConfig.builder().build();
        pool = new JedisPooled(new HostAndPort(host, port), clientConfig);
    }

    public RedisRepository() {
        initConnection();
    }

    public static JedisPooled getPool() {
        return pool;
    }

    public static Jsonb getJsonb() {
        return jsonb;
    }

    public void clearCache() throws JedisConnectionException {
        pool.flushDB();
    }

    @Override
    public void close() throws Exception {
        pool.close();
        jsonb.close();
    }
}
