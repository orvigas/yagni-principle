package com.orvigas.yagni.extensibility.solution;

/**
 * Validates and confirms an order directly, with no event bus or listener indirection.
 * Counterpart to {@link com.orvigas.yagni.extensibility.violation.OrderProcessor}, which
 * reaches the same result by publishing lifecycle events to a bus nothing has ever
 * listened on.
 *
 * @author orvigas@gmail.com
 */
public class OrderProcessor {

    /**
     * Validates and processes an order.
     *
     * @param order order to process
     * @return a confirmation message
     * @throws IllegalArgumentException if the order amount is not positive
     */
    public String process(Order order) {
        if (order.amount().signum() <= 0) {
            throw new IllegalArgumentException("Order amount must be positive: " + order.amount());
        }
        return "Order " + order.orderId() + " processed: $" + order.amount();
    }
}
