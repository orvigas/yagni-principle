package com.orvigas.yagni.pricing.solution;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class FlatPercentageDiscountCalculatorTest {

    private final FlatPercentageDiscountCalculator calculator = new FlatPercentageDiscountCalculator();

    @ParameterizedTest
    @CsvSource({
            "100.00, 10, 90.00",
            "50.00, 50, 25.00",
            "200.00, 0, 200.00"
    })
    void appliesTheSameDiscountAsTheStrategyBasedEngine(BigDecimal price, BigDecimal percentage,
            BigDecimal expected) {
        BigDecimal result = calculator.applyDiscount(price, percentage);

        assertThat(result).isEqualByComparingTo(expected);
    }
}
