import java.util.Scanner;
public class ifcondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your mark: ");
        double mark =sc.nextDouble();
        if (mark >35) {
            System.out.println("pass");
        }
        sc.close();
         
    }
}
