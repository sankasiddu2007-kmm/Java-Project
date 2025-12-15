package service.impl;

import service.AnalyticsService;
import model.Student;
import model.Mark;
import service.GradePolicy;
import service.SimpleGradePolicy;
import java.io.*;
import java.util.*;

public class AnalyticsServiceImpl implements AnalyticsService {

    private List<Student> students = new ArrayList<>();
    private List<Mark> marks = new ArrayList<>();
    private GradePolicy gradePolicy = new SimpleGradePolicy();

    // Load Students from CSV (3 columns: rollNo, name, section)
    public void loadStudents(String filename) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null)
            {
                String[] parts = line.split(",");
                if (parts.length < 3) 
                {
                    throw new Exception("Invalid CSV format");
                }
                Student s = new Student(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[0].trim() + "@kluniversity.in",
                    parts[2].trim()
                );
                students.add(s);
            }
            System.out.println("✓ Loaded " + students.size() + " students");
        }
    }

    // Load Marks from CSV (3 columns: rollNo, subject, marks)
    public void loadMarks(String filename) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 3) {
                    throw new Exception("Invalid CSV format");
                }

                double m = Double.parseDouble(parts[2].trim());
                if (m < 0 || m > 100) {
                    throw new Exception("Invalid marks");
                }

                Mark mark = new Mark(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[1].trim(),
                    m
                );
                marks.add(mark);
            }
            System.out.println("✓ Loaded " + marks.size() + " marks records");
            calculateAverages();
        }
    }

    // Calculate average marks for each student
    private void calculateAverages() {
        for (Student s : students) {
            double sum = 0;
            int count = 0;
            for (Mark m : marks) {
                if (m.getRollNo().equals(s.getRollNo())) {
                    sum += m.getMarks();
                    count++;
                }
            }
            double avg = (count > 0) ? sum / count : 0;
            s.setAverageMarks(avg);
        }
    }

    // MENU OPTION 1: View Subject Statistics
    @Override
    public void showSubjectStatistics() {
        Scanner sc = new Scanner(System.in);
        List<String> subjects = new ArrayList<>();
        
        // Get unique subjects
        for (Mark m : marks) {
            if (!subjects.contains(m.getSubjectCode())) {
                subjects.add(m.getSubjectCode());
            }
        }

        System.out.println("\n========== AVAILABLE SUBJECTS ==========");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println((i + 1) + ". " + subjects.get(i));
        }
        System.out.print("Select Subject (Number): ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > subjects.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        String subCode = subjects.get(choice - 1);
        
        // Get all marks for this subject
        List<Double> subMarks = new ArrayList<>();
        String subName = "";
        for (Mark m : marks) {
            if (m.getSubjectCode().equals(subCode)) {
                subMarks.add(m.getMarks());
                subName = m.getSubjectName();
            }
        }

        if (subMarks.isEmpty()) {
            System.out.println("No marks found for this subject!");
            return;
        }

        // Sort marks
        Collections.sort(subMarks);

        // Calculate Mean
        double sum = 0;
        for (double mark : subMarks) {
            sum += mark;
        }
        double mean = sum / subMarks.size();

        // Calculate Median
        double median;
        int size = subMarks.size();
        if (size % 2 == 0) {
            median = (subMarks.get(size / 2 - 1) + subMarks.get(size / 2)) / 2.0;
        } else {
            median = subMarks.get(size / 2);
        }

        // Calculate Standard Deviation
        double sumSq = 0;
        for (double mark : subMarks) {
            sumSq += Math.pow(mark - mean, 2);
        }
        double variance = sumSq / subMarks.size();
        double stdDev = Math.sqrt(variance);

        // Count pass/fail
        int pass = 0;
        int fail = 0;
        for (double mark : subMarks) {
            if (mark >= 40) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("\n========== SUBJECT STATISTICS ==========");
        System.out.println("Subject Code: " + subCode);
        System.out.println("Subject Name: " + subName);
        System.out.println("Total Students: " + subMarks.size());
        System.out.println("Mean: " + String.format("%.2f", mean));
        System.out.println("Median: " + String.format("%.2f", median));
        System.out.println("Standard Deviation: " + String.format("%.2f", stdDev));
        System.out.println("Highest Marks: " + subMarks.get(subMarks.size() - 1));
        System.out.println("Lowest Marks: " + subMarks.get(0));
        System.out.println("Pass Count: " + pass);
        System.out.println("Fail Count: " + fail);
        System.out.println("========================================\n");
    }

    // MENU OPTION 2: View Rank List
    @Override
    public void showRankList() {
        // Sort students by average marks
        List<Student> ranked = new ArrayList<>(students);
        for (int i = 0; i < ranked.size(); i++) {
            for (int j = i + 1; j < ranked.size(); j++) {
                if (ranked.get(i).getAverageMarks() < ranked.get(j).getAverageMarks()) {
                    Student temp = ranked.get(i);
                    ranked.set(i, ranked.get(j));
                    ranked.set(j, temp);
                }
            }
        }

        System.out.println("\n========== RANK LIST ==========");
        System.out.println(String.format("%-6s %-10s %-20s %-10s", "Rank", "Roll No", "Name", "Average"));
        System.out.println("----------------------------------------------");
        for (int i = 0; i < ranked.size(); i++) {
            Student s = ranked.get(i);
            System.out.println(String.format("%-6d %-10s %-20s %-10.2f",
                i + 1, s.getRollNo(), s.getName(), s.getAverageMarks()));
        }
        System.out.println("===============================\n");
    }

    // MENU OPTION 3: View Grade Distribution
    @Override
    public void showGradeDistribution() {
        Map<String, Integer> gradeCount = new HashMap<>();
        
        for (Student s : students) {
            String grade = gradePolicy.assignGrade(s.getAverageMarks());
            if (gradeCount.containsKey(grade)) {
                gradeCount.put(grade, gradeCount.get(grade) + 1);
            } else {
                gradeCount.put(grade, 1);
            }
        }

        System.out.println("\n========== GRADE DISTRIBUTION ==========");
        for (String grade : gradeCount.keySet()) {
            System.out.println("Grade " + grade + ": " + gradeCount.get(grade) + " students");
        }
        System.out.println("========================================\n");
    }

    // MENU OPTION 4: Generate Report
    @Override
    public List<String> generateReport() {
        List<String> report = new ArrayList<>();
        report.add("Rank,Roll No,Name,Section,Average Marks,Grade");

        // Sort students by average marks
        List<Student> ranked = new ArrayList<>(students);
        for (int i = 0; i < ranked.size(); i++) {
            for (int j = i + 1; j < ranked.size(); j++) {
                if (ranked.get(i).getAverageMarks() < ranked.get(j).getAverageMarks()) {
                    Student temp = ranked.get(i);
                    ranked.set(i, ranked.get(j));
                    ranked.set(j, temp);
                }
            }
        }

        for (int i = 0; i < ranked.size(); i++) {
            Student s = ranked.get(i);
            String grade = gradePolicy.assignGrade(s.getAverageMarks());
            String line = String.format("%d,%s,%s,%s,%.2f,%s",
                i + 1, s.getRollNo(), s.getName(), s.getSection(), s.getAverageMarks(), grade);
            report.add(line);
        }
        return report;
    }
}
