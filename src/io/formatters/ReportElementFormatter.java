package io.formatters;

import java.time.LocalDate;
import java.time.YearMonth;

public interface ReportElementFormatter {
  String formatHeader();
  String formatSectionTitle(String title);
  String formatMonthlyRow(YearMonth month, double amount);
  String formatCategoryRow(String category, double amount, double maxAmount);
  String formatGrandTotal(double total);
  String formatRecentEntriesHeader();
  String formatRecentEntryRow(LocalDate date, String category, double amount, String notes);
  String formatFooter();
  String formatAmount(double amount);
  default String formatSectionEnd(String title) {
    return "";
  }
}
