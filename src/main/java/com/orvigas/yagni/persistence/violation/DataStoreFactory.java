package com.orvigas.yagni.persistence.violation;

/**
 * Resolves a {@link DataStoreBackend} to its {@link DataStore} implementation. Every
 * caller in this codebase passes {@link DataStoreBackend#IN_MEMORY}; the backend has
 * never actually varied at a call site. See
 * {@link com.orvigas.yagni.persistence.solution.UserStore} for the same store constructed
 * directly, with no backend selection at all.
 *
 * @author orvigas@gmail.com
 */
public final class DataStoreFactory {

    private DataStoreFactory() {
    }

    /**
     * Resolves the store implementation for the given backend.
     *
     * @param backend backend to resolve
     * @return a store backed by the requested backend
     */
    public static DataStore<User, String> create(DataStoreBackend backend) {
        return switch (backend) {
            case IN_MEMORY -> new InMemoryUserStore();
            case JDBC -> new JdbcUserStoreStub();
            case MONGO -> new MongoUserStoreStub();
        };
    }
}
