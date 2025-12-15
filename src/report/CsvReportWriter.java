package report;

import java.io.*;
import java.util.List;

public class CsvReportWriter implements ReportWriter {
    
    @Override
    public void writeReport(List<String> data, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("✓ Report exported successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
