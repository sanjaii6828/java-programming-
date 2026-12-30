import java.util.*;
public class set2 {
    public static void main(String[] args) {
        ArrayList<Integer> marks=new ArrayList<Integer>();
        marks.add(50);
        marks.add(40);
        marks.add(70);
        marks.add(90);
        marks.add(80);
        System.out.println(marks);
        Collections.sort(marks);
        System.out.print("Ascending order: ");
        System.out.println(marks);
        System.out.print("Decending order: " );
        Collections.sort(marks, Collections.reverseOrder());
        System.out.println(marks);
    }
}
