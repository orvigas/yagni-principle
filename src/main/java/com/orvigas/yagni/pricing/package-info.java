/**
 * Discount pricing scenario for the YAGNI principle demonstration.
 *
 * <p>Only one promotion has ever run: a flat percentage off the list price. The
 * {@code violation} package still dispatches through a strategy-per-promotion mechanism
 * anticipating promotion types marketing never asked for, three of which were never
 * finished; the {@code solution} package applies the one discount the business actually
 * runs.
 */
package com.orvigas.yagni.pricing;
