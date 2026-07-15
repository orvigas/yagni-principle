package com.orvigas.yagni.persistence.violation;

/**
 * A registered user.
 *
 * @param id unique identifier
 * @param name display name
 * @param email contact email address
 * @author orvigas@gmail.com
 */
public record User(String id, String name, String email) {
}
