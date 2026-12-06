package Assignment_1;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Scanner;

public class Task_1 {
    public static void run(CopyOnWriteArrayList<String> course, Scanner input) {

        if (course.isEmpty()) {
            for (int i = 0; i < 60; i++) {
                course.add("STIWK" + String.valueOf(3014 + i));
            }

            System.out.println("60 course records generated successfully!");
        } else {
            System.out.println("Course records have already been initialized.");
        }

        System.out.println(course);
        System.out.println("The total number of course: " + course.size());

        System.out.print("Please enter a course name to check: ");
        String courseName = input.nextLine();

        if(course.contains(courseName)){
            System.out.println("The course name is exists");
        }else{
            System.out.println("The course name is not exists");
        }

        System.out.println("The registered course in index position 10 is: " + course.get(10));
    }
}