/**
 * Event-driven order processing — an extension mechanism nothing extends.
 *
 * <p>{@link OrderProcessor} publishes lifecycle events through an {@link OrderEventBus} so
 * that {@link OrderLifecycleListener} implementations could observe or react to processing,
 * but no listener has ever been registered by this application. See
 * {@link com.orvigas.yagni.extensibility.solution} for the same behavior with no event
 * bus at all.
 */
package com.orvigas.yagni.extensibility.violation;
