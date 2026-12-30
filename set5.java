import java.util.*;
class Student{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
}
class NameComparator implements Comparator<Student> {
    public int Compare(Student s1, Student s2){
        return s1.name.compareTo(s2.name);
    }
}
public class set5 {
    public static void main(String[] args) {
        ArrayList<Student> students=new ArrayList<Student>();
        students.add(new Student(101, "abc", 85));
        Collections.sort(students);
        System.out.println();
        for(Student s:students){
            System.out.println(s.id+ " "+s.name+" "+" "+s.marks);
        }
    }
}

