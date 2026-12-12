package Assignment_1;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Random;
import java.util.Scanner;

public class Task_3 {

    public static void initializeRecords(ConcurrentHashMap<String, String> registeredCourse){
        Random rand = new Random();

        String[] courseCodes = {
                "STIWK3014",
                "STIWK3015",
                "STIWK3016",
                "STIWK3017",
                "STIWK3018",
                "STIWK3019"
        };

        for (int i = 0; i < 50; i++) {
            String code = courseCodes[rand.nextInt(courseCodes.length)];

            int number = 305762;
            registeredCourse.put(Integer.toString(number + i), code);
        }
    }

    public static void run(ConcurrentHashMap<String, String> registeredCourse, Scanner input) {

        System.out.println(registeredCourse.keySet());

        System.out.println("Please select a specific matric number above to retrieve the course registered.");
        System.out.print("Please enter the matric number: ");

        String matricNumber = input.nextLine();

        if (registeredCourse.containsKey(matricNumber)) {
            System.out.println("This is the course that registered by " + matricNumber + " : " + registeredCourse.get(matricNumber));

            System.out.print("Are you want to update it registered course? (y/n): ");

            char answer = input.next().charAt(0);
            input.nextLine();

            if (Character.toLowerCase(answer) == 'y') {
                System.out.print("Please enter the new registered course: ");
                String newCourse = input.nextLine();

                if (newCourse.matches("STIWK301[4-9]")) {

                    registeredCourse.replace(matricNumber, newCourse);

                    System.out.println("The course for " + matricNumber
                            + " has been updated to " + registeredCourse.get(matricNumber));

                } else {
                    System.out.println("Invalid course code. Please enter STIWK3014 to STIWK3019.");
                }
            }
        } else {
            System.out.println("The matric number " + matricNumber + " does not exist.");
        }

        System.out.print("Are you want to delete the a student registration? (y/n): ");

        char answer2 = input.next().charAt(0);
        input.nextLine();

        if (Character.toLowerCase(answer2) == 'y') {
            System.out.print("Please enter the student matric number: ");
            String matricNumber2 = input.nextLine();

            if (registeredCourse.containsKey(matricNumber2)) {
                registeredCourse.remove(matricNumber2);
                System.out.println("Student registration deleted successfully.");
            } else {
                System.out.println("The student matric number " + matricNumber2 + " does not exist.");
            }
        }

        System.out.println("\n========== UPDATED REGISTRATION RECORDS ==========");
        System.out.println("All student registrations: " + registeredCourse);
        System.out.println("All registered course codes: " + registeredCourse.values());
        System.out.println("Total student registrations: " + registeredCourse.size());

        System.out.println("\nPress Enter to return to Main Menu");
        input.nextLine();
    }
}
