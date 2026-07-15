/**
 * Report export scenario for the YAGNI principle demonstration.
 *
 * <p>Exactly one report format has ever been requested: PDF, uncompressed, unencrypted,
 * in {@code en-US}. The {@code violation} package still routes every export through a
 * four-field options object anticipating formats and processing steps nobody has asked
 * for; the {@code solution} package exports the one format actually needed.
 */
package com.orvigas.yagni.configuration;
