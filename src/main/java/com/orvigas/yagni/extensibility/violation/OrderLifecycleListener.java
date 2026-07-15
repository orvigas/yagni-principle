package com.orvigas.yagni.extensibility.violation;

/**
 * Extension point for observing {@link OrderProcessor} activity. Default no-op methods
 * let an implementer override only the hook it cares about — a shape suited to
 * third-party plugins. No listener has ever been registered by this application; every
 * order is processed with an empty {@link OrderEventBus}.
 *
 * @author orvigas@gmail.com
 */
public interface OrderLifecycleListener {

    /**
     * Called before an order begins processing.
     *
     * @param order order about to be processed
     */
    default void beforeProcess(Order order) {
    }

    /**
     * Called after an order finishes processing successfully.
     *
     * @param order order that was processed
     */
    default void afterProcess(Order order) {
    }

    /**
     * Called when processing an order fails.
     *
     * @param order order that failed to process
     * @param error the failure
     */
    default void onError(Order order, RuntimeException error) {
    }
}
