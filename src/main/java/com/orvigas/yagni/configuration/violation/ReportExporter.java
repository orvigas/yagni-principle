package com.orvigas.yagni.configuration.violation;

import java.util.List;

/**
 * Renders a report in any of four formats, with optional compression and encryption
 * markers, chosen through {@link ExportOptions}. Only the PDF branch, with both flags
 * false, has ever been exercised by a real caller. See
 * {@link com.orvigas.yagni.configuration.solution.PdfReportExporter} for the same PDF
 * output produced without an options object.
 *
 * @author orvigas@gmail.com
 */
public class ReportExporter {

    /**
     * Renders a report according to the given options.
     *
     * @param title report title
     * @param lines content lines, in order
     * @param options format and processing configuration
     * @return the rendered report
     */
    public String export(String title, List<String> lines, ExportOptions options) {
        String body = switch (options.format()) {
            case PDF -> renderPdf(title, lines);
            case CSV -> renderCsv(title, lines);
            case XML -> renderXml(title, lines);
            case YAML -> renderYaml(title, lines);
        };

        if (options.encrypt()) {
            body = "[encrypted]" + body;
        }
        if (options.compress()) {
            body = "[compressed]" + body;
        }
        return body;
    }

    private String renderPdf(String title, List<String> lines) {
        StringBuilder body = new StringBuilder("%PDF-1.4 ").append(title).append(System.lineSeparator());
        for (String line : lines) {
            body.append("- ").append(line).append(System.lineSeparator());
        }
        return body.toString();
    }

    private String renderCsv(String title, List<String> lines) {
        StringBuilder body = new StringBuilder(title).append(System.lineSeparator());
        for (String line : lines) {
            body.append(line).append(System.lineSeparator());
        }
        return body.toString();
    }

    private String renderXml(String title, List<String> lines) {
        StringBuilder body = new StringBuilder("<report><title>").append(title).append("</title>");
        for (String line : lines) {
            body.append("<line>").append(line).append("</line>");
        }
        return body.append("</report>").toString();
    }

    private String renderYaml(String title, List<String> lines) {
        StringBuilder body = new StringBuilder("title: ").append(title).append(System.lineSeparator());
        body.append("lines:").append(System.lineSeparator());
        for (String line : lines) {
            body.append("  - ").append(line).append(System.lineSeparator());
        }
        return body.toString();
    }
}
