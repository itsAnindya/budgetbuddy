package io.formatters;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import util.TextUtils;

public class TxtReportElementFormatter implements ReportElementFormatter {
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    
    @Override
    public String formatHeader() {
        // writer.write("=====================================\n");
        // writer.write("       BUDGETBUDDY EXPENSE REPORT    \n");
        // writer.write("=====================================\n\n");
        return "=====================================\n" +
               "       BUDGETBUDDY EXPENSE REPORT    \n" +
               "=====================================\n\n";
    }
    
    @Override
    public String formatSectionTitle(String title) {
        return title + "\n" + TextUtils.separator(60) + "\n";
    }
    
    @Override
    public String formatMonthlyRow(YearMonth month, double amount) {
        return String.format("%-10s : %12s\n",
            month.format(monthFormatter),
            formatAmount(amount));
    }
    
    @Override
    public String formatCategoryRow(String category, double amount, double maxAmount) {
        String bar = TextUtils.createBar(amount, maxAmount, 30);
        return String.format("%-15s %12s  %s\n", category, formatAmount(amount), bar);
    }
    
    @Override
    public String formatGrandTotal(double total) {
        return TextUtils.separator(60) + "\n" +
               String.format("GRAND TOTAL: %s\n", formatAmount(total)) +
               TextUtils.separator(60) + "\n";
    }
    
    @Override
    public String formatRecentEntriesHeader() {
        return "\nRECENT ENTRIES (Last 10)\n" + TextUtils.separator(60) + "\n";
    }
    
    @Override
    public String formatRecentEntryRow(LocalDate date, String category, double amount, String notes) {
        return String.format("%s  %-12s %10s  %s\n",
            date.format(dateFormatter),
            category,
            formatAmount(amount),
            notes);
    }
    
    @Override
    public String formatFooter() {
        return "";
    }
    
    @Override
    public String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }
}