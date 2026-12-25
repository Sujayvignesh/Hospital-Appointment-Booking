package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SortedListRepository<T> {

    private final List<T> storage = new ArrayList<>();
    private final Comparator<T> comparator;

    public SortedListRepository(Comparator<T> comparator) {
        this.comparator = Objects.requireNonNull(comparator);
    }

    public void save(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");

        storage.add(entity);
        storage.sort(comparator);
    }

    public List<T> findAll() {
        return List.copyOf(storage);
    }

    public int count() {
        return storage.size();
    }

    public boolean delete(T entity) {
        Objects.requireNonNull(entity, "Entity cannot be null.");
        return storage.remove(entity);
    }
}