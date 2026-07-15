package com.orvigas.yagni.configuration.solution;

import static org.assertj.core.api.Assertions.assertThat;

import com.orvigas.yagni.configuration.violation.ExportFormat;
import com.orvigas.yagni.configuration.violation.ExportOptions;
import com.orvigas.yagni.configuration.violation.ReportExporter;
import java.util.List;
import org.junit.jupiter.api.Test;

class PdfReportExporterTest {

    private final PdfReportExporter exporter = new PdfReportExporter();

    @Test
    void rendersTheSamePdfBodyAsTheOptionsBasedExporter() {
        List<String> lines = List.of("Q1: 100", "Q2: 150");
        ReportExporter violationExporter = new ReportExporter();
        ExportOptions defaults = new ExportOptions(ExportFormat.PDF, false, false, "en-US");

        String result = exporter.export("Sales Report", lines);

        assertThat(result).isEqualTo(violationExporter.export("Sales Report", lines, defaults));
    }
}
