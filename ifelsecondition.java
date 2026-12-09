import java.util.Scanner;
public class ifelsecondition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter mark of student 1:");
        double mark1 = sc.nextDouble();
        System.out.println("enter mark of student 2:");
        double mark2 = sc.nextDouble();
        if (mark1>mark2){
            System.out.println("student 1 is higher");
        }else{
            System.out.println("student 2 is higher or equal to student 1");
        }    
        sc.close();
    }
}
