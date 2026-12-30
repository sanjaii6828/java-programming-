import java.util.*;
class empl implements Comparable<empl>{
    int id;
    String name;
    int salary;

    empl(int id,String name,int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(empl s){
        return this.id - s.id;
    }
}
public class set4{
    public static void main(String[] args) {
        ArrayList<empl> emp = new ArrayList<>();
        emp.add(new empl(1012, "Abc", 85));
        emp.add(new empl(1022, "xyz", 90));
        emp.add(new empl(1032, "xxy", 60));
        emp.add(new empl(1014, "aaa", 54));
        Collections.sort(emp);
        System.out.println("Employee sorted by salary: ");
        for(empl s : emp){
            System.out.println(s.id + " "+s.name+" "+s.salary);
        }
    }
}




