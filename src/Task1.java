
import java.util.concurrent.CopyOnWriteArrayList;

public class Task1 {

    public static void main(String[] args) {

        // Create CopyOnWriteArrayList
        CopyOnWriteArrayList<String> registrations =
                new CopyOnWriteArrayList<>();

        // Add 50 course registration records
        String[] courses = {
                "STIWK3014", "STIDK3013", "STIWK2124",
                "STIA1113", "STQM1203"
        };

        for (int i = 1; i <= 50; i++) {

            String course = courses[(i - 1) % courses.length];

            registrations.add("Student " + i + " - " + course);
        }

        // 1. Display all registration records
        System.out.println("=== ALL REGISTRATION RECORDS ===");

        for (String record : registrations) {
            System.out.println(record);
        }

        // 2. Display total registration requests
        System.out.println("\nTotal Registration Requests: "
                + registrations.size());

        // 3. Check whether a specific course exists
        String searchCourse = "STIWK3014";
        boolean found = false;

        for (String record : registrations) {

            if (record.contains(searchCourse)) {
                found = true;
                break;
            }
        }

        System.out.println("\nDoes " + searchCourse + " exist? "
                + found);

        // 4. Retrieve registration record at index 10
        System.out.println("\nRegistration at Index 10:");

        System.out.println(registrations.get(10));
    }
}
