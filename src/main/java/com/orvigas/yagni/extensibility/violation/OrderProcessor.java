package com.orvigas.yagni.extensibility.violation;

/**
 * Validates and confirms an order, publishing lifecycle events through an
 * {@link OrderEventBus} around each step. No listener has ever been registered on that
 * bus by this application, so the events are published to nobody. See
 * {@link com.orvigas.yagni.extensibility.solution.OrderProcessor} for the same validation
 * and confirmation with no event bus at all.
 *
 * @author orvigas@gmail.com
 */
public class OrderProcessor {

    private final OrderEventBus eventBus;

    /**
     * Creates a processor that publishes lifecycle events to the given bus.
     *
     * @param eventBus bus to publish lifecycle events to
     */
    public OrderProcessor(OrderEventBus eventBus) {
        this.eventBus = eventBus;
    }

    /**
     * Validates and processes an order.
     *
     * @param order order to process
     * @return a confirmation message
     * @throws IllegalArgumentException if the order amount is not positive
     */
    public String process(Order order) {
        eventBus.publishBefore(order);
        try {
            if (order.amount().signum() <= 0) {
                throw new IllegalArgumentException("Order amount must be positive: " + order.amount());
            }
            String confirmation = "Order " + order.orderId() + " processed: $" + order.amount();
            eventBus.publishAfter(order);
            return confirmation;
        } catch (IllegalArgumentException error) {
            eventBus.publishError(order, error);
            throw error;
        }
    }
}
