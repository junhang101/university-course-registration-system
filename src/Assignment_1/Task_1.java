package Assignment_1;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Scanner;
import java.util.Random;

public class Task_1 {
    public static void run(CopyOnWriteArrayList<String> course, Scanner input) {

        if (course.isEmpty()) {

            String[] courseCodes = {
                    "STIWK3014",
                    "STIWK3015",
                    "STIWK3016",
                    "STIWK3017",
                    "STIWK3018"
            };

            Random rand = new Random();

            for (int i = 0; i < 60; i++) {
                int randomIndex = rand.nextInt(courseCodes.length);

                course.add(courseCodes[randomIndex]);
            }

            System.out.println("60 course registration records generated successfully!");

        } else {
            System.out.println("Course records have already been initialized.");
        }

        System.out.println(course);
        System.out.println("Total number of course registration records: " + course.size());

        System.out.print("Please enter a course code to check: ");
        String courseName = input.nextLine().toUpperCase();

        if(course.contains(courseName)){
            System.out.println("The course exists in the registration records.");
        }else{
            System.out.println("The course does not exist in the registration records.");
        }

        System.out.println("The registered course in index position 10 is: " + course.get(10));

        System.out.println("\nPress Enter to return to Main Menu");
        input.nextLine();
    }
}