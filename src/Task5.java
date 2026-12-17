
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Task5 {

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
