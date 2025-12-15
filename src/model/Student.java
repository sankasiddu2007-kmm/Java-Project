package model;

public class Student extends Person {
    private String section;
    private double averageMarks;

    public Student(String rollNo, String name, String email, String section) {
        super(rollNo, name, email);
        this.section = section;
        this.averageMarks = 0.0;
    }

    public String getSection() {
        return section;
    }

    public double getAverageMarks() {
        return averageMarks;
    }

    public void setAverageMarks(double averageMarks) {
        this.averageMarks = averageMarks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo='" + rollNo + '\'' +
                ", name='" + name + '\'' +
                ", section='" + section + '\'' +
                ", averageMarks=" + averageMarks +
                '}';
    }
}
