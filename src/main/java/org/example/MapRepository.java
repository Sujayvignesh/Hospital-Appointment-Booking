package org.example;

import java.util.*;

public class MapRepository<T, ID> implements GenericRepository<T, ID> {

    private final Map<ID, T> storage = new HashMap<>();

    private final java.util.function.Function<T, ID> idExtractor;

    public MapRepository(java.util.function.Function<T, ID> idExtractor) {
        this.idExtractor = Objects.requireNonNull(idExtractor);
    }

    @Override
    public void save(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");

        ID id = Objects.requireNonNull(
                idExtractor.apply(entity),
                "Entity ID cannot be null."
        );

        storage.put(id, entity);
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(
                Objects.requireNonNull(id, "ID cannot be null.")
        ));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean deleteById(ID id) {
        return storage.remove(
                Objects.requireNonNull(id, "ID cannot be null.")
        ) != null;
    }
}