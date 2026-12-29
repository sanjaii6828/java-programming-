import java.util.*;
public class collection3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> salary= new ArrayList<Integer>();
        System.out.print("Enter 5 salaries: ");
        for(int i=0;i<5;i++){
            salary.add(sc.nextInt());
        }
        System.out.println("Display all salaries: "+salary);
        System.out.println("Display all salaries: "+salary.size());
        System.out.println("salary contains 25000: "+salary.contains(25000));
        salary.set(1,100000);
        System.out.println("updated salary: "+salary);
        sc.close();
    }
}
