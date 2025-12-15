package report;

public class ReportWriterFactory {
    
    public static ReportWriter createReportWriter(String type) {
        if ("CSV".equalsIgnoreCase(type)) {
            return new CsvReportWriter();
        }
        return new CsvReportWriter(); // Default
    }
}
