
import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4 {

    public static void main(String[] args) {

        // Create ConcurrentLinkedQueue
        ConcurrentLinkedQueue<String> queue =
                new ConcurrentLinkedQueue<>();

        // 1. Add registration requests
        queue.offer("Student S001 - STIWK3014");
        queue.offer("Student S002 - STIDK3013");
        queue.offer("Student S003 - STIWK2124");
        queue.offer("Student S004 - STIA1113");
        queue.offer("Student S005 - STQM1203");

        // 2. Display the first request waiting
        System.out.println("=== REGISTRATION QUEUE ===");

        System.out.println("First request waiting:");
        System.out.println(queue.peek());

        // 3. Process and remove requests one by one
        System.out.println("\n=== PROCESSING REQUESTS ===");

        while (!queue.isEmpty()) {

            String request = queue.poll();

            System.out.println("Processing: " + request);
        }

        // 4. Check whether queue is empty
        System.out.println("\nIs the queue empty? "
                + queue.isEmpty());

        System.out.println("All registration requests processed.");
    }
}
