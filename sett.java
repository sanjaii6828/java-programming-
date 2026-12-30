import java.util.*;
class Studentt implements Comparable<Studentt>{
    int id;
    String name;
    int marks;

    Studentt(int id,String name,int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int compareTo(Studentt s){
        return this.marks - s.marks;
    }
}
public class sett{
    public static void main(String[] args) {
        ArrayList<Studentt> students = new ArrayList<>();
        students.add(new Studentt(101, "Abc", 85));
        students.add(new Studentt(102, "xyz", 90));
        students.add(new Studentt(103, "xxy", 60));
        students.add(new Studentt(104, "aaa", 54));
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for(Studentt s : students){
            System.out.println(s.id + " "+s.name+" "+s.marks);
        }
    }
}




