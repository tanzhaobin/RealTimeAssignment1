
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Task5 {

    public static void main(String[] args) {

        // Create registration data
        ConcurrentHashMap<String, String> registrations =
                new ConcurrentHashMap<>();

        // Course codes
        String[] courses = {
                "STIWK3014",
                "STIDK3013",
                "STIWK2124",
                "STIA1113",
                "STQM1203"
        };

        // Add 50 student registration records
        for (int i = 1; i <= 50; i++) {

            String studentID = String.format("S%03d", i);

            String course = courses[(i - 1) % courses.length];

            registrations.put(studentID, course);
        }

        // Display thread names during parallel processing
        System.out.println("=== PARALLEL STREAM PROCESSING ===");

        registrations.entrySet()
                .parallelStream()
                .forEach(entry -> {

                    System.out.println(
                            "Thread: "
                                    + Thread.currentThread().getName()
                                    + " | Student: "
                                    + entry.getKey()
                                    + " | Course: "
                                    + entry.getValue()
                    );
                });

        // Count students for each course
        System.out.println("\n=== COURSE REGISTRATION COUNT ===");

        Map<String, Long> courseCounts =
                new ConcurrentHashMap<>();

        for (String course : courses) {

            long count = registrations.entrySet()
                    .parallelStream()
                    .filter(entry ->
                            entry.getValue().equals(course))
                    .count();

            courseCounts.put(course, count);

            System.out.println(course + " : " + count
                    + " students");
        }

        // Identify the most popular course
        String popularCourse = "";
        long highestCount = 0;

        for (Map.Entry<String, Long> entry :
                courseCounts.entrySet()) {

            if (entry.getValue() > highestCount) {

                highestCount = entry.getValue();

                popularCourse = entry.getKey();
            }
        }

        System.out.println("\n=== MOST POPULAR COURSE ===");

        System.out.println("Course: " + popularCourse);

        System.out.println("Total Students: " + highestCount);
    }
}
