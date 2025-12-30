package io.formatters;

public class TxtFormatterFactory extends ReportFormatterFactory {
  @Override
  public ReportElementFormatter createElementFormatter() {
    return new TxtReportElementFormatter();
  }
}
