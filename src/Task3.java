
import java.util.concurrent.ConcurrentHashMap;

public class Task3 {

    public static void main(String[] args) {

        ConcurrentHashMap<String, String> registrations =
                new ConcurrentHashMap<>();

        String[] courses = {
                "STIWK3014",
                "STIDK3013",
                "STIWK2124",
                "STIA1113",
                "STQM1203"
        };

        for (int i = 1; i <= 50; i++) {

            String studentID = String.format("S%03d", i);

            String course = courses[(i - 1) % courses.length];

            registrations.put(studentID, course);
        }

        System.out.println("=== ALL REGISTRATIONS ===");

        registrations.forEach((student, course) ->
                System.out.println(student + " : " + course)
        );

        String searchID = "S001";

        System.out.println("\nCourse registered by "
                + searchID + ": "
                + registrations.get(searchID));

        registrations.replace("S001", "STIWK3014", "STIDK3013");

        System.out.println("\nAfter updating S001:");

        System.out.println("S001 : "
                + registrations.get("S001"));

        String checkID = "S010";

        System.out.println("\nDoes " + checkID + " exist? "
                + registrations.containsKey(checkID));

        registrations.remove("S050");

        System.out.println("\nAfter removing S050:");

        System.out.println("Does S050 exist? "
                + registrations.containsKey("S050"));

        System.out.println("\n=== UPDATED REGISTRATIONS ===");

        registrations.forEach((student, course) ->
                System.out.println(student + " : " + course)
        );

        System.out.println("\nTotal Registrations: "
                + registrations.size());
    }
}
