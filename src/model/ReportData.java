package model;

import java.util.List;

public class ReportData {

    private List<Student> students;

    public ReportData() {}

    public ReportData(List<Student> students) {
        this.students = students;
    }

    public List<Student> getStudents() {
        return students;
    }
}
