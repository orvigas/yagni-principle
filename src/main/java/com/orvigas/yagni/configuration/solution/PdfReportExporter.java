package com.orvigas.yagni.configuration.solution;

import java.util.List;

/**
 * Renders a report as PDF — the only format, compression setting, encryption setting,
 * and locale this codebase has ever needed. Counterpart to
 * {@link com.orvigas.yagni.configuration.violation.ReportExporter}, which reaches the
 * same output through a four-field options object.
 *
 * @author orvigas@gmail.com
 */
public class PdfReportExporter {

    /**
     * Renders a report as PDF.
     *
     * @param title report title
     * @param lines content lines, in order
     * @return the rendered report
     */
    public String export(String title, List<String> lines) {
        StringBuilder body = new StringBuilder("%PDF-1.4 ").append(title).append(System.lineSeparator());
        for (String line : lines) {
            body.append("- ").append(line).append(System.lineSeparator());
        }
        return body.toString();
    }
}
