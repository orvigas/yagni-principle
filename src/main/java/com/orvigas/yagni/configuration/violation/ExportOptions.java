package com.orvigas.yagni.configuration.violation;

/**
 * Configuration for a single {@link ReportExporter} call. Every construction site in this
 * codebase passes {@code (PDF, false, false, "en-US")} — the fields exist for output
 * variation that has never been requested.
 *
 * @param format output format to render
 * @param compress whether to mark the rendered body as compressed
 * @param encrypt whether to mark the rendered body as encrypted
 * @param locale locale identifier used to format the export
 * @author orvigas@gmail.com
 */
public record ExportOptions(ExportFormat format, boolean compress, boolean encrypt, String locale) {
}
