
import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4 {

    public static void main(String[] args) {

        ConcurrentLinkedQueue<String> queue =
                new ConcurrentLinkedQueue<>();

        queue.offer("Student S001 - STIWK3014");
        queue.offer("Student S002 - STIDK3013");
        queue.offer("Student S003 - STIWK2124");
        queue.offer("Student S004 - STIA1113");
        queue.offer("Student S005 - STQM1203");

        System.out.println("=== REGISTRATION QUEUE ===");

        System.out.println("First request waiting:");
        System.out.println(queue.peek());

        System.out.println("\n=== PROCESSING REQUESTS ===");

        while (!queue.isEmpty()) {

            String request = queue.poll();

            System.out.println("Processing: " + request);
        }

        System.out.println("\nIs the queue empty? "
                + queue.isEmpty());

        System.out.println("All registration requests processed.");
    }
}
