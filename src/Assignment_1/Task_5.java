
package Assignment_1;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Scanner;

public class Task_5 {

    public static void run(ConcurrentHashMap<String, String> registeredCourse, Scanner input) {

        if (registeredCourse.isEmpty()) {
            System.out.println("There are no student registration records to analyse.");
            System.out.println("\nPress Enter to return to Main Menu");
            input.nextLine();
            return;
        }

        System.out.println("Courses registered: ");

        registeredCourse.entrySet().parallelStream()
                .sorted(Map.Entry.comparingByKey())
                .forEachOrdered(course ->
                        System.out.println(Thread.currentThread().getName() + " -> " + course));

        var total = registeredCourse.values().parallelStream()
                .peek(course ->
                        System.out.println(Thread.currentThread().getName() + " is processing " + course))
                .collect(Collectors.groupingByConcurrent(
                        course -> course,
                        Collectors.counting()));

        System.out.println("\nConcurrent course registration summary:");
        System.out.println(total);

        // Count registrations for each course using filter() and count()
        System.out.println("\nCourse registration count:");

        registeredCourse.values().stream()
                .distinct()
                .sorted()
                .forEach(course -> {
                    long count = registeredCourse.values().stream()
                            .filter(code -> code.equals(course))
                            .count();

                    System.out.println(course + " = " + count);
                });

        // Identify the most popular course
        total.entrySet().stream()
                .max(Map.Entry.<String, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .ifPresent(e ->
                        System.out.println(Thread.currentThread().getName()
                                + " -> Most popular course: " + e.getKey() + ": " + e.getValue()));

        System.out.println("\nPress Enter to return to Main Menu");
        input.nextLine();
    }
}
