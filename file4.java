import java.util.Scanner;
import java.util.*;

public class file4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("numeric system");
            try {
                int salary = sc.nextInt();
                int bonus = sc.nextInt();
                int total = salary + bonus;
                System.out.println(total);
            } catch (InputMismatchException e) {
                System.out.println("enter the numeric numbers");
            }
            System.out.println("salary checked");
        } catch (Exception e) {
            System.out.println();
        }
        System.out.println("Application completed");
        sc.close();
    }
}
