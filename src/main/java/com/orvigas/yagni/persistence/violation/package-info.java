/**
 * Backend-selectable user storage — infrastructure built for a migration that never
 * happened.
 *
 * <p>{@link DataStoreFactory} resolves a {@link DataStoreBackend} to a {@link DataStore}
 * implementation, but {@link DataStoreBackend#IN_MEMORY} is the only value any caller has
 * ever passed. {@link JdbcUserStoreStub} and {@link MongoUserStoreStub} were scaffolded
 * for a database migration that was anticipated and never requested, and were never
 * carried past a stub because nothing has ever exercised them. See
 * {@link com.orvigas.yagni.persistence.solution} for the same behavior with one
 * concrete store.
 */
package com.orvigas.yagni.persistence.violation;
