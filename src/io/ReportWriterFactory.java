package io;

public final class ReportWriterFactory {

    private static ReportWriterFactory uniqueInstance;

    private ReportWriterFactory() {
        // Prevent instantiation
    }

    public static ReportWriterFactory getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new ReportWriterFactory();
        }
        return uniqueInstance;
    }

    public ReportWriter getReportWriter(ReportFormat format) {
        switch (format) {
            case TXT -> {
                return new TxtReportWriter();
            }
            case HTML -> {
                return new HtmlReportWriter();
            }
            default ->
                throw new IllegalArgumentException("Unsupported report format: " + format);
        }
    }
}
