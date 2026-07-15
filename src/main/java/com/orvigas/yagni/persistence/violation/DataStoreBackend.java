package com.orvigas.yagni.persistence.violation;

/**
 * Storage backends {@link DataStoreFactory} is prepared to resolve. Every caller in this
 * codebase passes {@link #IN_MEMORY}; {@link #JDBC} and {@link #MONGO} exist for a
 * database migration that has never been requested.
 *
 * @author orvigas@gmail.com
 */
public enum DataStoreBackend {
    IN_MEMORY,
    JDBC,
    MONGO
}
