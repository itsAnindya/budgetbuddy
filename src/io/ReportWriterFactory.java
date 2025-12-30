package io;

import io.formatters.HtmlFormatterFactory;
import io.formatters.ReportFormatterFactory;
import io.formatters.TxtFormatterFactory;

public final class ReportWriterFactory {
    private static ReportWriterFactory uniqueInstance;

    private ReportWriterFactory() {}

    public static ReportWriterFactory getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new ReportWriterFactory();
        }
        return uniqueInstance;
    }

    public ReportWriter getReportWriter(ReportFormat format) {
        ReportFormatterFactory formatterFactory;
        String reportType;
        
        switch (format) {
            case TXT:
                formatterFactory = new TxtFormatterFactory();
                reportType = "Text";
                break;
            case HTML:
                formatterFactory = new HtmlFormatterFactory();
                reportType = "HTML";
                break;
            default:
                throw new IllegalArgumentException("Unsupported report format: " + format);
        }
        
        return new UnifiedReportWriter(formatterFactory, reportType);
    }
}