package com.orvigas.yagni.persistence.violation;

import java.util.List;
import java.util.Optional;

/**
 * A backend-agnostic store, implemented so callers could in principle swap the underlying
 * database without changing call sites. Every caller in this codebase resolves this
 * interface to {@link InMemoryUserStore} through {@link DataStoreFactory}.
 *
 * @param <T> entity type
 * @param <ID> entity identifier type
 * @author orvigas@gmail.com
 */
public interface DataStore<T, ID> {

    /**
     * Persists an entity, replacing any existing entity with the same identifier.
     *
     * @param entity entity to persist
     * @return the persisted entity
     */
    T save(T entity);

    /**
     * Looks up an entity by identifier.
     *
     * @param id entity identifier
     * @return the matching entity, or empty if none exists
     */
    Optional<T> findById(ID id);

    /**
     * Returns every stored entity, in insertion order.
     *
     * @return all stored entities
     */
    List<T> findAll();
}
