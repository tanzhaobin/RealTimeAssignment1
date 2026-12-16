
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Task2 {

    public static void main(String[] args) {

        // Create a Concurrent Set
        Set<String> courses = ConcurrentHashMap.newKeySet();

        // 1. Add course codes
        courses.add("STIWK3014");
        courses.add("STIDK3013");
        courses.add("STIWK2124");
        courses.add("STIA1113");
        courses.add("STQM1203");

        // 2. Attempt to add duplicate course codes
        courses.add("STIWK3014");
        courses.add("STIDK3013");

        // 3. Display all unique course codes
        System.out.println("=== UNIQUE COURSE CODES ===");

        for (String course : courses) {
            System.out.println(course);
        }

        // 4. Check whether a course exists
        String searchCourse = "STIWK3014";

        System.out.println("\nDoes " + searchCourse + " exist? "
                + courses.contains(searchCourse));

        // 5. Remove one course code
        courses.remove("STIA1113");

        System.out.println("\nAfter removing STIA1113:");

        for (String course : courses) {
            System.out.println(course);
        }

        // 6. Display total unique courses
        System.out.println("\nTotal Unique Courses: "
                + courses.size());
    }
}
