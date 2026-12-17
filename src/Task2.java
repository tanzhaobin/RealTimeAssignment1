
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Task2 {

    public static void main(String[] args) {

        Set<String> courses = ConcurrentHashMap.newKeySet();

        courses.add("STIWK3014");
        courses.add("STIDK3013");
        courses.add("STIWK2124");
        courses.add("STIA1113");
        courses.add("STQM1203");

        courses.add("STIWK3014");
        courses.add("STIDK3013");

        System.out.println("=== UNIQUE COURSE CODES ===");

        for (String course : courses) {
            System.out.println(course);
        }

        String searchCourse = "STIWK3014";

        System.out.println("\nDoes " + searchCourse + " exist? "
                + courses.contains(searchCourse));

        courses.remove("STIA1113");

        System.out.println("\nAfter removing STIA1113:");

        for (String course : courses) {
            System.out.println(course);
        }

        System.out.println("\nTotal Unique Courses: "
                + courses.size());
    }
}
