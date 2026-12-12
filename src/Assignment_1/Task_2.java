package Assignment_1;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.Scanner;

public class Task_2 {

    public static void run(CopyOnWriteArraySet<String> courseCode, Scanner input) {

        if (courseCode.isEmpty()) {

            courseCode.add("STIWK3014");
            courseCode.add("STIWK3015");
            courseCode.add("STIWK3016");
            courseCode.add("STIWK3017");
            courseCode.add("STIWK3018");

            System.out.println("5 unique course codes initialized successfully!");

        } else {
            System.out.println("Course codes have already been initialized.");
        }

        System.out.println(courseCode);

        System.out.println("Total course codes: " + courseCode.size());

        System.out.println("Now we are trying to add a course that already exists!");
        System.out.println("Now we are trying to add STIWK3014.");
        boolean added = courseCode.add("STIWK3014");

        System.out.println("Was the course added successfully? " + added);

        System.out.print("Please enter a course code to check whether exists: ");
        String code = input.nextLine().toUpperCase();

        if (courseCode.contains(code)) {
            System.out.println(code + " exists in the Set.");
        } else {
            System.out.println(code + " does not exist in the Set.");
        }

        System.out.println("Now we are trying to delete a course that already exists!");
        System.out.println("Now we are trying to delete STIWK3018.");
        System.out.println("The system now showing: " + courseCode.remove("STIWK3018"));

        System.out.println(courseCode);
        System.out.println("Total course codes: " + courseCode.size());

        System.out.println("\nPress Enter to return to Main Menu");
        input.nextLine();
    }
}
