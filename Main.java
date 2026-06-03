import BuilderPatteren.Student;
import singletonDP.DoubleCheckSingleton;
import singletonDP.SingleTon;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {
//        Student st=new Student(25,"harish");

//        ************Builder design pattern************
//        Student st=new Student.Builder()
//                .setAge(25)
//                .setName("Harish")
//                .setClgName("JNTUH")
//                .setGradYear(2022)
//                .setPassedOut(true)
//                .setPhoneNumber("9505856020")
//                .build();
//
//        System.out.println(st);

//        ****************SingleTon Design Pattern**************

//        SingleTon instance1=SingleTon.getInstance();
//        SingleTon instance2=SingleTon.getInstance();
//        System.out.println(instance1==instance2);
        ExecutorService es = Executors.newFixedThreadPool(20);

        for(int i = 0; i < 20; i++) {
            es.submit(() -> {
                System.out.println(
                        DoubleCheckSingleton.getInstance().hashCode()
                );
            });
        }

        es.shutdown();
    }

}
