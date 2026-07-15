package com.orvigas.yagni.pricing.violation;

/**
 * Promotion types {@link PricingEngine} is prepared to price. Every caller in this
 * codebase selects {@link #FLAT_PERCENTAGE}; the other three were scaffolded for
 * promotions marketing discussed and never launched.
 *
 * @author orvigas@gmail.com
 */
public enum PricingStrategy {
    FLAT_PERCENTAGE,
    BOGO,
    TIERED,
    LOYALTY_POINTS
}
