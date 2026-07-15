package com.orvigas.yagni.pricing.violation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

/**
 * Resolves a {@link PricingStrategy} to its {@link DiscountStrategy}. Every caller in
 * this codebase passes {@link PricingStrategy#FLAT_PERCENTAGE}; the strategy has never
 * actually varied at a call site. See
 * {@link com.orvigas.yagni.pricing.solution.FlatPercentageDiscountCalculator} for the
 * same discount computed directly, with no strategy resolution at all.
 *
 * @author orvigas@gmail.com
 */
public final class PricingStrategyResolver {

    private static final Map<PricingStrategy, DiscountStrategy> STRATEGIES = Map.of(
            PricingStrategy.FLAT_PERCENTAGE, PricingStrategyResolver::flatPercentage,
            PricingStrategy.BOGO, PricingStrategyResolver::buyOneGetOne,
            PricingStrategy.TIERED, PricingStrategyResolver::tiered,
            PricingStrategy.LOYALTY_POINTS, PricingStrategyResolver::loyaltyPoints);

    private PricingStrategyResolver() {
    }

    /**
     * Resolves the discount computation for the given strategy.
     *
     * @param strategy strategy to resolve
     * @return the matching discount computation
     */
    public static DiscountStrategy resolve(PricingStrategy strategy) {
        return STRATEGIES.get(strategy);
    }

    private static BigDecimal flatPercentage(BigDecimal price, BigDecimal percentage) {
        BigDecimal discount = price.multiply(percentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.subtract(discount);
    }

    private static BigDecimal buyOneGetOne(BigDecimal price, BigDecimal percentage) {
        throw new UnsupportedOperationException("BOGO pricing was never finished - no promotion has required it");
    }

    private static BigDecimal tiered(BigDecimal price, BigDecimal percentage) {
        throw new UnsupportedOperationException("Tiered pricing was never finished - no promotion has required it");
    }

    private static BigDecimal loyaltyPoints(BigDecimal price, BigDecimal percentage) {
        throw new UnsupportedOperationException(
                "Loyalty-points pricing was never finished - no promotion has required it");
    }
}
