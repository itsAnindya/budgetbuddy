package io.formatters;

public class HtmlFormatterFactory extends ReportFormatterFactory {
  @Override
  public ReportElementFormatter createElementFormatter() {
    return new HtmlReportElementFormatter();
  }
}