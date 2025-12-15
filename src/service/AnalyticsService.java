package service;

import java.util.List;

public interface AnalyticsService {
    void showSubjectStatistics();
    void showRankList();
    void showGradeDistribution();
    List<String> generateReport();
}
