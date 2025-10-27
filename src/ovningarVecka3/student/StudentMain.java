package ovningarVecka3.student;

public class StudentMain {
    static void main(String[] args) {
        Student student1 = new Student("Lilly", 10);
        //student1.promote();

        System.out.println("Årskurs: " + student1.getGrade());
        System.out.println("Stadie: " + student1.getSchoolStage());
    }

}
