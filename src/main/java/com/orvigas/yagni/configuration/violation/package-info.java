/**
 * Multi-format report export — configurability that isn't earning its keep.
 *
 * <p>{@link ReportExporter} accepts an {@link ExportOptions} record spanning four
 * independent knobs — format, compression, encryption, locale — but every caller in this
 * codebase constructs it with the same four values. See
 * {@link com.orvigas.yagni.configuration.solution} for the same behavior with no options
 * object at all.
 */
package com.orvigas.yagni.configuration.violation;
