package io;

import io.formatters.ReportElementFormatter;
import io.formatters.ReportFormatterFactory;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import model.Expense;
import service.ExpenseRepository;
import service.Summarizer;

public class UnifiedReportWriter implements ReportWriter {
    private final ReportFormatterFactory formatterFactory;
    private final String reportType;
    
    public UnifiedReportWriter(ReportFormatterFactory formatterFactory, String reportType) {
        this.formatterFactory = formatterFactory;
        this.reportType = reportType;
    }
    
    @Override
    public void writeReport(String filePath, ExpenseRepository repository) throws IOException {
        List<Expense> allExpenses = repository.findAll();
        Summarizer summarizer = new Summarizer(allExpenses);
        ReportElementFormatter formatter = formatterFactory.createElementFormatter();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Header
            writer.write(formatter.formatHeader());
            
            // Monthly Summary
            writer.write(formatter.formatSectionTitle("MONTHLY SUMMARY"));
            Map<YearMonth, Double> monthlyTotals = summarizer.monthlyTotals();
            for (Map.Entry<YearMonth, Double> entry : monthlyTotals.entrySet()) {
                writer.write(formatter.formatMonthlyRow(entry.getKey(), entry.getValue()));
            }
            // if (reportType.equals("HTML")) writer.write("</table>\n");
            writer.write(formatter.formatSectionEnd("MONTHLY SUMMARY"));
            writer.write("\n");
            
            // Category Breakdown
            writer.write(formatter.formatSectionTitle("CATEGORY BREAKDOWN (All Time)"));
            Map<String, Double> categoryTotals = summarizer.categoryTotals(null);
            double maxAmount = categoryTotals.values().stream()
                    .max(Double::compareTo)
                    .orElse(1.0);
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                writer.write(formatter.formatCategoryRow(
                    entry.getKey(), 
                    entry.getValue(), 
                    maxAmount));
            }
            writer.write("\n");
            
            // Grand Total
            writer.write(formatter.formatGrandTotal(summarizer.grandTotal()));
            
            // Recent Entries
            writer.write(formatter.formatRecentEntriesHeader());
            int count = 0;
            for (int i = allExpenses.size() - 1; i >= 0 && count < 10; i--, count++) {
                Expense exp = allExpenses.get(i);
                writer.write(formatter.formatRecentEntryRow(
                    exp.getDate(),
                    exp.getCategory(),
                    exp.getAmount(),
                    exp.getNotes()));
            }
            
            // Footer
            writer.write(formatter.formatFooter());
        }
        
        System.out.println(reportType + " report written to: " + filePath);
    }
}