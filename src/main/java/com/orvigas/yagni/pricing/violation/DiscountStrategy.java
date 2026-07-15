package com.orvigas.yagni.pricing.violation;

import java.math.BigDecimal;

/**
 * Computes a discounted price from a list price and a percentage. One implementation per
 * {@link PricingStrategy}, resolved by {@link PricingStrategyResolver}.
 *
 * @author orvigas@gmail.com
 */
@FunctionalInterface
public interface DiscountStrategy {

    /**
     * Applies a discount to a price.
     *
     * @param price list price
     * @param percentage discount percentage, from 0 to 100
     * @return the discounted price
     */
    BigDecimal apply(BigDecimal price, BigDecimal percentage);
}
