package com.orvigas.yagni.configuration.violation;

/**
 * Output formats {@link ReportExporter} is prepared to render. Every caller in this
 * codebase selects {@link #PDF}; the other three exist for a multi-format requirement
 * that has never materialized.
 *
 * @author orvigas@gmail.com
 */
public enum ExportFormat {
    PDF,
    CSV,
    XML,
    YAML
}
