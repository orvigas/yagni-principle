package com.orvigas.yagni.persistence.solution;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UserStoreTest {

    private final UserStore store = new UserStore();

    @Test
    void savesAndLooksUpAUser() {
        User saved = store.save(new User("u1", "Ada Lovelace", "ada@example.com"));

        assertThat(store.findById("u1")).contains(saved);
        assertThat(store.findAll()).containsExactly(saved);
    }

    @Test
    void returnsEmptyForAnUnknownId() {
        assertThat(store.findById("missing")).isEmpty();
    }
}
