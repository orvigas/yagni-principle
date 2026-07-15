package com.orvigas.yagni.persistence.violation;

import java.util.List;
import java.util.Optional;

/**
 * {@link DataStore} implementation scaffolded for a relational-database backend that was
 * anticipated during the interface's design but has never been required — no environment
 * this application has run in has needed anything but {@link InMemoryUserStore}. It was
 * never carried past a stub because nothing has ever exercised it.
 *
 * @author orvigas@gmail.com
 */
public class JdbcUserStoreStub implements DataStore<User, String> {

    @Override
    public User save(User user) {
        throw new UnsupportedOperationException("JDBC backend was never finished - no environment has required it");
    }

    @Override
    public Optional<User> findById(String id) {
        throw new UnsupportedOperationException("JDBC backend was never finished - no environment has required it");
    }

    @Override
    public List<User> findAll() {
        throw new UnsupportedOperationException("JDBC backend was never finished - no environment has required it");
    }
}
