package com.orvigas.yagni.persistence.violation;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * {@link DataStore} implementation backed by a map. The only backend
 * {@link DataStoreFactory} has ever actually been asked to resolve.
 *
 * @author orvigas@gmail.com
 */
public class InMemoryUserStore implements DataStore<User, String> {

    private final Map<String, User> users = new LinkedHashMap<>();

    @Override
    public User save(User user) {
        users.put(user.id(), user);
        return user;
    }

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public List<User> findAll() {
        return List.copyOf(users.values());
    }
}
