package com.orvigas.yagni.pricing.violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PricingEngineTest {

    private final PricingEngine engine = new PricingEngine();

    @ParameterizedTest
    @CsvSource({
            "100.00, 10, 90.00",
            "50.00, 50, 25.00",
            "200.00, 0, 200.00"
    })
    void appliesTheFlatPercentageDiscount(BigDecimal price, BigDecimal percentage, BigDecimal expected) {
        BigDecimal result = engine.applyDiscount(price, PricingStrategy.FLAT_PERCENTAGE, percentage);

        assertThat(result).isEqualByComparingTo(expected);
    }

    @Test
    void bogoPricingWasNeverFinished() {
        assertThatThrownBy(() -> engine.applyDiscount(BigDecimal.TEN, PricingStrategy.BOGO, BigDecimal.TEN))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void tieredPricingWasNeverFinished() {
        assertThatThrownBy(() -> engine.applyDiscount(BigDecimal.TEN, PricingStrategy.TIERED, BigDecimal.TEN))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void loyaltyPointsPricingWasNeverFinished() {
        assertThatThrownBy(
                () -> engine.applyDiscount(BigDecimal.TEN, PricingStrategy.LOYALTY_POINTS, BigDecimal.TEN))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
