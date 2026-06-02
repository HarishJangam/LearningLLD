import BuilderPatteren.Student;

public class Main {

    public static void main(String[] args) {
//        Student st=new Student(25,"harish");
        Student st=new Student.Builder()
                .setAge(25)
                .setName("Harish")
                .setClgName("JNTUH")
                .setGradYear(2022)
                .setPassedOut(true)
                .setPhoneNumber("9505856020")
                .build();

        System.out.println(st);
    }
}
