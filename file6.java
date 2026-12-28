import java.util.Scanner;
import java.util.*;
public class file6 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int age=sc.nextInt();
        if (age<18){
            throw new IllegalArgumentException("not eligible to vote");
        }
        System.out.println("eligible to vote");
        sc.close();
        
    }

}
