package com.orvigas.yagni.pricing.violation;

import java.math.BigDecimal;

/**
 * Applies a discount by resolving a {@link PricingStrategy} to its
 * {@link DiscountStrategy} through {@link PricingStrategyResolver}. Only
 * {@link PricingStrategy#FLAT_PERCENTAGE} has ever been exercised by a real caller. See
 * {@link com.orvigas.yagni.pricing.solution.FlatPercentageDiscountCalculator} for the
 * same discount computed without strategy resolution.
 *
 * @author orvigas@gmail.com
 */
public class PricingEngine {

    /**
     * Applies a discount to a price under the given strategy.
     *
     * @param price list price
     * @param strategy promotion type to apply
     * @param percentage discount percentage, from 0 to 100
     * @return the discounted price
     */
    public BigDecimal applyDiscount(BigDecimal price, PricingStrategy strategy, BigDecimal percentage) {
        DiscountStrategy discountStrategy = PricingStrategyResolver.resolve(strategy);
        return discountStrategy.apply(price, percentage);
    }
}
