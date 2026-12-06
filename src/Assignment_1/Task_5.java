package Assignment_1;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Task_5 {

    public static void run(ConcurrentHashMap<String, String> registeredCourse) {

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
        System.out.println(total);

        total.entrySet().stream()
                .max(Map.Entry.<String, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .ifPresent(e ->
                        System.out.println(Thread.currentThread().getName()
                                + " -> Most popular course: " + e.getKey() + ": " + e.getValue()));
    }
}
