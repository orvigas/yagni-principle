package com.orvigas.yagni.pricing.solution;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Applies a flat percentage discount to a price — the one promotion this business has
 * ever run. Counterpart to
 * {@link com.orvigas.yagni.pricing.violation.PricingEngine}, which reaches the same
 * result through a strategy-per-promotion dispatch mechanism built for three other
 * promotion types nobody has ever launched.
 *
 * @author orvigas@gmail.com
 */
public class FlatPercentageDiscountCalculator {

    /**
     * Applies a flat percentage discount to a price.
     *
     * @param price list price
     * @param percentage discount percentage, from 0 to 100
     * @return the discounted price
     */
    public BigDecimal applyDiscount(BigDecimal price, BigDecimal percentage) {
        BigDecimal discount = price.multiply(percentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.subtract(discount);
    }
}
