package StudentInformationSystem;

import java.util.HashMap;
import java.util.Map;

public class StudentSystem {
    Map<Integer, Student> students;

    public StudentSystem() {
        this.students = new HashMap<>();
    }
     public void addStudent(Student student){
        students.put(student.getStudentId(),student);
         System.out.println("Telebe "+ student.getFullName()+ " Ugurla elave edildi");
     }
     public Student findStudentById(int studentId){
        return students.get(studentId);
     }
     public void printAllStudents(){
        if (students.isEmpty()){
            System.out.println("Sistemde hec bir telebe yoxdur");
            return;
        }
         System.out.println("Butun telebeler");
        for (Student student: students.values()){
            student.getFullName();
            student.getStudentId();
            student.getGrades();
        }
     }

     public  Student getTopPerformer(){
        if (students.isEmpty()){
            return null;
        }
        Student topStudent= null;
        double highestAverage = 0.0;

        for (Student student: students.values()){
            double average = student.getAverageGrade();
            if (average>highestAverage){
                highestAverage=average;
                topStudent= student;
            }
        }
        return  topStudent;
     }
    public void printStudentsBySubject(String subject) {
        System.out.println(subject + "' fenni uzre telebeler ");
        boolean found = false;
        for (Student student : students.values()) {
            if (student.getGrades().containsKey(subject)) {
                System.out.println("ID: " + student.getStudentId() + ", Ad: " + student.getFullName() + ", '" + subject + "' uzre qiymet: " + student.getGrades().get(subject));
                found = true;
            }
        }
        if (!found) {
            System.out.println("Heç bir telebede '" + subject + "' fenni tapılmadı.");
        }

    }


}
