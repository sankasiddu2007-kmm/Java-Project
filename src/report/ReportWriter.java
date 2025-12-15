package report;

import java.util.List;

public interface ReportWriter {
    void writeReport(List<String> data, String filename);
}
