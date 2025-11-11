package org.example.repository;

import java.util.List;

public interface Repository<T> extends AutoCloseable {
    boolean create(T object);

    T read(long key);

    boolean update(T object);

    boolean delete(long id);

    List<T> findAll();
}
