
package com.hospital.repository;

import java.util.*;

public class GenericRepository<T, ID> {

    private final Map<ID, T> data = new HashMap<>();

    // Save data
    public void save(ID id, T entity) {
        if (id == null || entity == null) {
            throw new IllegalArgumentException(
                    "ID and Entity cannot be null");
        }
        data.put(id, entity);
    }

    // Find by ID
    public Optional<T> findById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return Optional.ofNullable(data.get(id));
    }

    // Get all records
    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    // Delete record
    public boolean deleteById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return data.remove(id) != null;
    }

    // Check record
    public boolean existsById(ID id) {
        return data.containsKey(id);
    }

    // Get total records
    public int count() {
        return data.size();
    }
}
