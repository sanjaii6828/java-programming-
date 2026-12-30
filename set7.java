import java.util.*;
public class set7 {
    public static void main(String[] args) {
        HashSet<String> course=new HashSet<String>();
        course.add("java");
        course.add("python");
        course.add("C++");
        course.add(null);
        course.add(null);
        course.add("Rust");
        course.add("java script");
        course.add("C++");
        System.out.println(course);
        System.out.println(course.contains("java"));
        System.out.println(course.remove("C++"));
        course.add("C");
        System.out.println(course);
        System.out.println(course.size());
        System.out.println(course.isEmpty());
    }
}
