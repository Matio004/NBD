package org.example.repository;

public interface Repository<T> {
    boolean create(T object);

    T read(long key);

    boolean update(T object);

    boolean delete(T object);
}
