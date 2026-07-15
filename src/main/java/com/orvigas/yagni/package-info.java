/**
 * YAGNI Principle Portfolio — a demonstration of the You Aren't Gonna Need It principle.
 *
 * <h2>Overview</h2>
 *
 * This portfolio project illustrates YAGNI through four realistic scenarios, each showing
 * a "violation" (generality or infrastructure built for a requirement that was anticipated
 * but never arrived) alongside its "solution" (the same behavior, built for the requirement
 * that actually exists). The goal is to show that YAGNI violations have concrete costs —
 * configuration surfaces nobody exercises, backends that were never finished because nobody
 * needed to finish them, extension points with no extension — not just aesthetic preference.
 *
 * <h2>Scenarios</h2>
 *
 * <ul>
 *   <li><strong>configuration</strong>: An export options object carrying format, compression,
 *       encryption, and locale knobs vs. a single method for the one format ever produced</li>
 *   <li><strong>persistence</strong>: A pluggable storage interface with unfinished JDBC and
 *       MongoDB backends vs. a concrete store backed directly by the one backend ever used</li>
 *   <li><strong>extensibility</strong>: An event bus and listener interface built for plugins
 *       that were never requested vs. a processor that performs its steps directly</li>
 *   <li><strong>pricing</strong>: A strategy-per-promotion dispatch mechanism where three of
 *       four strategies were never finished vs. the one calculation the business actually runs</li>
 * </ul>
 *
 * <h2>Package Structure</h2>
 *
 * Each scenario lives under {@code com.orvigas.yagni.<scenario>} and contains:
 *
 * <ul>
 *   <li>{@code violation}: classes built for variation that was anticipated but never used</li>
 *   <li>{@code solution}: the same behavior scoped to the requirement that actually exists</li>
 * </ul>
 *
 * <h2>Design Principles</h2>
 *
 * <ul>
 *   <li>No external infrastructure: every scenario is self-contained plain Java, runnable
 *       with no database, broker, or network call</li>
 *   <li>Both sides work: the code path each scenario actually exercises is fully functional
 *       on both sides — the issue is unused surface area, not a correctness bug</li>
 *   <li>Behavior parity as the metric: solution tests exercise the same cases as their
 *       violation counterpart's real usage, proving the trim changed nothing observable</li>
 *   <li>Complete Javadoc: every class documents its role in the scenario and cross-references
 *       its counterpart</li>
 * </ul>
 */
package com.orvigas.yagni;
