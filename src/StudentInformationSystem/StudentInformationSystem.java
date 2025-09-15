package StudentInformationSystem;

public class StudentInformationSystem {
    public static void main(String[] args) {
        Student student1= new Student(1,"Ali Aliyev");
        Student student2= new Student(2,"Ferid Rzayev");
        Student student3= new Student(3,"Leyla Omarova");



        student1.addGrade("Riyaziyyat",95);
        student1.addGrade("Kimya",100);
        student1.addGrade("Fizika",90);

        student2.addGrade("Fizika",100);
        student2.addGrade("Riyaziyyat",90);
        student2.addGrade("Biologiya",85);


        student3.addGrade("Biologiya",75);
        student3.addGrade("Kimya",80);
        student3.addGrade("Fizika",95);


        StudentSystem system= new StudentSystem();
        system.addStudent(student1);
        system.addStudent(student2);
        system.addStudent(student3);

        system.printAllStudents();

        System.out.println("Telebe axtarisi");
        Student findStudentById=system.findStudentById(1);
       if (findStudentById!= null){
           System.out.println("Tapilan telebe: "+findStudentById.getStudentId()+" Ad "+findStudentById.getFullName());
       }else{
           System.out.println("id 1 ile telebe tapilmadi");
       }
       Student notFoundStudent= system.findStudentById(10);
       if (findStudentById==null){
           System.out.println("Tapilan telebe "+ notFoundStudent.getStudentId()+ " Ad " + notFoundStudent.getFullName());
       }else {
           System.out.println("10 Id li telebe tapilmadi: ");
       }

       Student topPerformer= system.getTopPerformer();
       if (topPerformer!=null){
           System.out.println("En yaxsi telebe");
           System.out.println("En yuksek ortalama bal: "+topPerformer.getFullName()+ " Orta bal: "+topPerformer.getAverageGrade());
       }
       system.printStudentsBySubject("Riyaziyyat");
       system.printStudentsBySubject("Geoqrafiya");

    }
}
