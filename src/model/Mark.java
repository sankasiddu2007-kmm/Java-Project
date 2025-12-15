package model;

public class Mark {
    private String rollNo;
    private String subjectCode;
    private String subjectName;
    private double marks;

    // Constructor
    public Mark(String rollNo, String subjectCode, String subjectName, double marks) {
        this.rollNo = rollNo;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.marks = marks;
    }

    // Getters
    public String getRollNo() {
        return rollNo;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public double getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "Mark{" +
                "rollNo='" + rollNo + '\'' +
                ", subjectCode='" + subjectCode + '\'' +
                ", subjectName='" + subjectName + '\'' +
                ", marks=" + marks +
                '}';
    }
}
