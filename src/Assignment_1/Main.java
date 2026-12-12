package Assignment_1;

import java.util.Scanner;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create shared concurrent collections
        CopyOnWriteArrayList<String> course = new CopyOnWriteArrayList<>();
        CopyOnWriteArraySet<String> courseCode = new CopyOnWriteArraySet<>();
        ConcurrentHashMap<String, String> registeredCourse = new ConcurrentHashMap<>();
        Task_3.initializeRecords(registeredCourse);
        ConcurrentLinkedQueue<String> registrationQueue = new ConcurrentLinkedQueue<>();
        Task_4.initializeRequests(registrationQueue);

        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("   UNIVERSITY COURSE REGISTRATION SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Manage Registration Records (List)");
            System.out.println("2. Manage Unique Course Codes (Set)");
            System.out.println("3. Manage Student Registrations (Map)");
            System.out.println("4. Process Registration Requests (Queue)");
            System.out.println("5. Analyse Registration Data (Parallel Stream)");
            System.out.println("0. Exit");
            System.out.println("==========================================");

            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
                choice = -1;
            }

            switch (choice) {

                case 1:
                    Task_1.run(course, input);
                    break;

                case 2:
                    Task_2.run(courseCode, input);
                    break;

                case 3:
                    System.out.println("\nManaging student registration records...");
                    System.out.println("Current number of student records: " + registeredCourse.size());
                    Task_3.run(registeredCourse, input);
                    break;

                case 4:
                    System.out.println("\nProcessing registration requests...");
                    Task_4.run(registrationQueue, input);
                    break;

                case 5:
                    System.out.println("\nAnalysing student registration records...");
                    System.out.println("Using the shared data from Task 3.");
                    Task_5.run(registeredCourse, input);
                    break;

                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
