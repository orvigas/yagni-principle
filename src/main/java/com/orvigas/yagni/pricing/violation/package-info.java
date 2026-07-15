/**
 * Strategy-per-promotion discount dispatch — three promotion types nobody has run.
 *
 * <p>{@link PricingEngine} resolves a {@link PricingStrategy} to a {@link DiscountStrategy}
 * through {@link PricingStrategyResolver}, but {@link PricingStrategy#FLAT_PERCENTAGE} is
 * the only value any caller has ever passed. The other three strategies were scaffolded
 * for promotions marketing discussed and never launched, and were never finished because
 * nothing has ever exercised them. See {@link com.orvigas.yagni.pricing.solution} for the
 * same discount with no strategy dispatch at all.
 */
package com.orvigas.yagni.pricing.violation;
