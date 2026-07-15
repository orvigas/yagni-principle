package com.orvigas.yagni.persistence.solution;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Stores users in memory — the one backend this application has ever run against.
 * Counterpart to {@link com.orvigas.yagni.persistence.violation.DataStoreFactory}, which
 * reaches the same storage through a backend-selectable interface and two unfinished
 * stub backends.
 *
 * @author orvigas@gmail.com
 */
public class UserStore {

    private final Map<String, User> users = new LinkedHashMap<>();

    /**
     * Persists a user, replacing any existing user with the same identifier.
     *
     * @param user user to persist
     * @return the persisted user
     */
    public User save(User user) {
        users.put(user.id(), user);
        return user;
    }

    /**
     * Looks up a user by identifier.
     *
     * @param id user identifier
     * @return the matching user, or empty if none exists
     */
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    /**
     * Returns every stored user, in insertion order.
     *
     * @return all stored users
     */
    public List<User> findAll() {
        return List.copyOf(users.values());
    }
}
