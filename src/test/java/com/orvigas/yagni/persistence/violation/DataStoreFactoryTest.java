package com.orvigas.yagni.persistence.violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DataStoreFactoryTest {

    @Test
    void resolvesTheInMemoryStoreThatEveryCallerActuallyUses() {
        DataStore<User, String> store = DataStoreFactory.create(DataStoreBackend.IN_MEMORY);

        assertThat(store).isInstanceOf(InMemoryUserStore.class);

        User saved = store.save(new User("u1", "Ada Lovelace", "ada@example.com"));

        assertThat(store.findById("u1")).contains(saved);
        assertThat(store.findAll()).containsExactly(saved);
    }

    @Test
    void theJdbcBackendWasNeverFinished() {
        DataStore<User, String> store = DataStoreFactory.create(DataStoreBackend.JDBC);

        assertThatThrownBy(() -> store.save(new User("u1", "Ada Lovelace", "ada@example.com")))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void theMongoBackendWasNeverFinished() {
        DataStore<User, String> store = DataStoreFactory.create(DataStoreBackend.MONGO);

        assertThatThrownBy(() -> store.findAll()).isInstanceOf(UnsupportedOperationException.class);
    }
}
