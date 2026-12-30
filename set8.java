import java.util.*;
public class set8 {
    public static void main(String[] args){
        LinkedHashSet<String> course=new LinkedHashSet<String>();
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
