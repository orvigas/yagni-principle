package com.orvigas.yagni.extensibility.violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderProcessorTest {

    @Test
    void processesAnOrderWithNoListenersRegistered() {
        OrderProcessor processor = new OrderProcessor(new OrderEventBus());
        Order order = new Order("o1", BigDecimal.valueOf(42));

        String confirmation = processor.process(order);

        assertThat(confirmation).isEqualTo("Order o1 processed: $42");
    }

    @Test
    void rejectsANonPositiveAmount() {
        OrderProcessor processor = new OrderProcessor(new OrderEventBus());
        Order order = new Order("o1", BigDecimal.ZERO);

        assertThatThrownBy(() -> processor.process(order)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void publishesLifecycleEventsWhenAListenerHappensToBeRegistered() {
        List<String> calls = new ArrayList<>();
        OrderEventBus eventBus = new OrderEventBus();
        eventBus.register(new OrderLifecycleListener() {
            @Override
            public void beforeProcess(Order order) {
                calls.add("before:" + order.orderId());
            }

            @Override
            public void afterProcess(Order order) {
                calls.add("after:" + order.orderId());
            }
        });
        OrderProcessor processor = new OrderProcessor(eventBus);

        processor.process(new Order("o1", BigDecimal.TEN));

        assertThat(calls).containsExactly("before:o1", "after:o1");
    }
}
