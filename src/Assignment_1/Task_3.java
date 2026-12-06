package Assignment_1;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Random;
import java.util.Scanner;

public class Task_3 {

    public static void initializeRecords(ConcurrentHashMap<String, String> registeredCourse){
        Random rand = new Random();

        for(int i = 0; i < 50; i++) {
            int randomNum = rand.nextInt(6) + 1;
            String code;
            switch(randomNum) {
                case 1:
                    code = "STIWK3014";
                    break;
                case 2:
                    code = "STIWK3015";
                    break;
                case 3:
                    code = "STIWK3016";
                    break;
                case 4:
                    code = "STIWK3017";
                    break;
                case 5:
                    code = "STIWK3018";
                    break;
                default:
                    code = "STIWK3019";
                    break;
            }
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

            if (answer == 'y') {
                System.out.print("Please enter the new registered course: ");
                String newCourse = input.nextLine();

                registeredCourse.replace(matricNumber, newCourse);

                System.out.println("The course for " + matricNumber + " has been updated to " + registeredCourse.get(matricNumber));
            }
        } else {
            System.out.println("The matric number " + matricNumber + " does not exist.");
        }

        System.out.print("Are you want to delete the a student registration? (y/n): ");

        char answer2 = input.next().charAt(0);
        input.nextLine();

        if (answer2 == 'y') {
            System.out.print("Please enter the student matric number: ");
            String matricNumber2 = input.nextLine();

            if (registeredCourse.containsKey(matricNumber2)) {
                registeredCourse.remove(matricNumber2);
                System.out.println("Student registration deleted successfully.");
            } else {
                System.out.println("The student matric number " + matricNumber2 + " does not exist.");
            }
        }

        System.out.println(registeredCourse);
        System.out.println("All registered course codes:");
        System.out.println(registeredCourse.values());
        System.out.println(registeredCourse.size());
    }
}
