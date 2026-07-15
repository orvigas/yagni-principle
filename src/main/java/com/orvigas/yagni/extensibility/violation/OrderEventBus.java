package com.orvigas.yagni.extensibility.violation;

import java.util.ArrayList;
import java.util.List;

/**
 * Fans out order lifecycle events to registered {@link OrderLifecycleListener}s. Every
 * bus constructed by this application starts, and stays, empty — nothing has ever
 * registered a listener.
 *
 * @author orvigas@gmail.com
 */
public class OrderEventBus {

    private final List<OrderLifecycleListener> listeners = new ArrayList<>();

    /**
     * Registers a listener to receive future events.
     *
     * @param listener listener to register
     */
    public void register(OrderLifecycleListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies listeners that an order is about to be processed.
     *
     * @param order order about to be processed
     */
    public void publishBefore(Order order) {
        listeners.forEach(listener -> listener.beforeProcess(order));
    }

    /**
     * Notifies listeners that an order finished processing successfully.
     *
     * @param order order that was processed
     */
    public void publishAfter(Order order) {
        listeners.forEach(listener -> listener.afterProcess(order));
    }

    /**
     * Notifies listeners that processing an order failed.
     *
     * @param order order that failed to process
     * @param error the failure
     */
    public void publishError(Order order, RuntimeException error) {
        listeners.forEach(listener -> listener.onError(order, error));
    }
}
