package Assignment_1;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Task_4 {

    public static void initializeRequests(ConcurrentLinkedQueue<String> courseCode) {

        courseCode.offer("STIWK3014");
        courseCode.offer("STIWK3015");
        courseCode.offer("STIWK3016");
        courseCode.offer("STIWK3017");
        courseCode.offer("STIWK3018");
        courseCode.offer("STIWK3019");
        courseCode.offer("STIWK3020");
    }

    public static void run(ConcurrentLinkedQueue<String> courseCode) {

        if (courseCode.isEmpty()) {
            System.out.println("There are no registration requests left!!!");
            return;
        }

        System.out.println("The first registration requests will be: " + courseCode.peek() + "\n");

        System.out.println("The registration process will began now!!!" + "\n");

        String request;

        while ((request = courseCode.poll()) != null) {
            System.out.println("The registration being processed is: " + request + "\n");
        }

        if(courseCode.isEmpty()){
            System.out.println("There is no registration requests left!!!");
        };
    }
}
