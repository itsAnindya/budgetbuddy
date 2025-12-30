package io.formatters;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class HtmlReportElementFormatter implements ReportElementFormatter {
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    
    @Override
    public String formatHeader() {
        return "<!DOCTYPE html>\n<html>\n<head>\n" +
               "<title>BudgetBuddy Expense Report</title>\n" +
               "<style>\n" +
               "body { font-family: Arial, sans-serif; margin: 20px; }\n" +
               "h1 { color: #333; }\n" +
               "table { border-collapse: collapse; width: 100%; margin-bottom: 20px; }\n" +
               "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n" +
               "th { background-color: #4CAF50; color: white; }\n" +
               ".bar { background-color: #4CAF50; height: 20px; display: inline-block; }\n" +
               ".total { font-weight: bold; font-size: 1.2em; color: #4CAF50; }\n" +
               "</style>\n</head>\n<body>\n" +
               "<h1>BudgetBuddy Expense Report</h1>\n";
    }
    
    @Override
    public String formatSectionTitle(String title) {
        if (title.equals("MONTHLY SUMMARY")) {
            return "<h2>Monthly Summary</h2>\n<table>\n" +
                   "<tr><th>Month</th><th>Total Amount</th></tr>\n";
        } else if (title.equals("CATEGORY BREAKDOWN (All Time)")) {
            return "<h2>Category Breakdown (All Time)</h2>\n<table>\n" +
                   "<tr><th>Category</th><th>Total Amount</th><th>Visual</th></tr>\n";
        }
        return "<h2>" + title + "</h2>\n";
    }
    
    @Override
    public String formatMonthlyRow(YearMonth month, double amount) {
        return String.format("<tr><td>%s</td><td>%s</td></tr>\n",
            month.format(monthFormatter),
            formatAmount(amount));
    }
    
    @Override
    public String formatCategoryRow(String category, double amount, double maxAmount) {
        int barWidth = (int) (200 * amount / maxAmount);
        String barHtml = String.format("<div class=\"bar\" style=\"width: %dpx;\"></div>", barWidth);
        return String.format("<tr><td>%s</td><td>%s</td><td>%s</td></tr>\n",
            category,
            formatAmount(amount),
            barHtml);
    }
    
    @Override
    public String formatGrandTotal(double total) {
        return "</table>\n" +
               String.format("<p class=\"total\">Grand Total: %s</p>\n", formatAmount(total));
    }
    
    @Override
    public String formatRecentEntriesHeader() {
        return "<h2>Recent Entries (Last 10)</h2>\n<table>\n" +
               "<tr><th>Date</th><th>Category</th><th>Amount</th><th>Notes</th></tr>\n";
    }
    
    @Override
    public String formatRecentEntryRow(LocalDate date, String category, double amount, String notes) {
        return String.format("<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>\n",
            date.format(dateFormatter),
            category,
            formatAmount(amount),
            notes);
    }
    
    @Override
    public String formatFooter() {
        return "</table>\n</body>\n</html>\n";
    }

    @Override
    public String formatSectionEnd(String title) {
        return "</table>\n";
    }
    
    @Override
    public String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }
}