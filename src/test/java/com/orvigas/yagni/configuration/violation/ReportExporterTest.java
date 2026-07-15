package com.orvigas.yagni.configuration.violation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReportExporterTest {

    private final ReportExporter exporter = new ReportExporter();

    @Test
    void rendersPdfWithDefaultOptions() {
        ExportOptions options = new ExportOptions(ExportFormat.PDF, false, false, "en-US");

        String result = exporter.export("Sales Report", List.of("Q1: 100", "Q2: 150"), options);

        assertThat(result).isEqualTo("%PDF-1.4 Sales Report" + System.lineSeparator()
                + "- Q1: 100" + System.lineSeparator()
                + "- Q2: 150" + System.lineSeparator());
    }

    @Test
    void rendersCsvWhenSelected() {
        ExportOptions options = new ExportOptions(ExportFormat.CSV, false, false, "en-US");

        String result = exporter.export("Sales Report", List.of("Q1,100"), options);

        assertThat(result).isEqualTo("Sales Report" + System.lineSeparator() + "Q1,100" + System.lineSeparator());
    }

    @Test
    void marksCompressionAndEncryptionWhenRequested() {
        ExportOptions options = new ExportOptions(ExportFormat.PDF, true, true, "en-US");

        String result = exporter.export("Sales Report", List.of(), options);

        assertThat(result).startsWith("[compressed][encrypted]%PDF-1.4 Sales Report");
    }
}
