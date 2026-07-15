package com.orvigas.yagni.extensibility.violation;

import java.math.BigDecimal;

/**
 * An order to be processed.
 *
 * @param orderId unique identifier
 * @param amount order total; must be positive
 * @author orvigas@gmail.com
 */
public record Order(String orderId, BigDecimal amount) {
}
