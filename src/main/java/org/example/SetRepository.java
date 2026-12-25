package org.example;

import java.util.*;

public class SetRepository<T> {

    private final Set<T> storage = new LinkedHashSet<>();

    public boolean save(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");
        return storage.add(entity);
    }

    public boolean contains(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");
        return storage.contains(entity);
    }

    public Set<T> findAll() {
        return Collections.unmodifiableSet(storage);
    }

    public boolean delete(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");
        return storage.remove(entity);
    }

    public int count() {
        return storage.size();
    }
}