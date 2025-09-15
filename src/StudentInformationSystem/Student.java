package StudentInformationSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Student {

    private int studentId;
    private String fullName;
    Map<String, Integer> grades;

    public Student(int studentId, String fullName) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.grades = new HashMap<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Map<String, Integer> getGrades() {
        return grades;
    }

    public void setGrades(Map<String, Integer> grades) {
        this.grades = grades;
    }
    public void addGrade(String subject, int grade){
       this.grades.put(subject,grade);
    }
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int grade :grades.values()){
            sum+=grade;
        }
        return (double) sum / grades.size();
    }
}
