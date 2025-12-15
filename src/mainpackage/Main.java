package mainpackage;

import java.util.Scanner;
import service.AnalyticsService;
import service.impl.AnalyticsServiceImpl;
import report.ReportWriter;
import report.CsvReportWriter;

public class Main 
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        AnalyticsService analytics = new AnalyticsServiceImpl();

        // Load data from CSV files
        try 
        {
            System.out.println("Loading data...");
            ((AnalyticsServiceImpl) analytics).loadStudents("src/data/students.csv.csv");
            ((AnalyticsServiceImpl) analytics).loadMarks("src/data/marks.csv.csv");
            System.out.println("Data loaded successfully!\n");
        } 
        catch (Exception e) 
        {
            System.out.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        while (true)
        {
            System.out.println("\n===== Academic Performance Analytics System =====");
            System.out.println("1. View Subject Statistics");
            System.out.println("2. View Rank List");
            System.out.println("3. View Grade Distribution");
            System.out.println("4. Export Report (CSV)");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    analytics.showSubjectStatistics();
                    break;

                case 2:
                    analytics.showRankList();
                    break;

                case 3:
                    analytics.showGradeDistribution();
                    break;

                case 4:
                    System.out.println("\nGenerating report...");
                    ReportWriter writer = new CsvReportWriter();
                    java.util.List<String> reportData = analytics.generateReport();
                    System.out.println("Report lines: " + reportData.size());
                    writer.writeReport(reportData, "grades.csv");
                    System.out.println("✓ Report exported to grades.csv\n");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
