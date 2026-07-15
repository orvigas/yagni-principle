package com.orvigas.yagni.extensibility.solution;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OrderProcessorTest {

    private final OrderProcessor processor = new OrderProcessor();

    @Test
    void processesAnOrder() {
        String confirmation = processor.process(new Order("o1", BigDecimal.valueOf(42)));

        assertThat(confirmation).isEqualTo("Order o1 processed: $42");
    }

    @Test
    void rejectsANonPositiveAmount() {
        Order order = new Order("o1", BigDecimal.ZERO);

        assertThatThrownBy(() -> processor.process(order)).isInstanceOf(IllegalArgumentException.class);
    }
}
