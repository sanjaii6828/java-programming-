import java.util.Scanner;
import java.util.*;
public class file8 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter password: ");
        String pass=sc.nextLine();
        if(pass.length()<8){
            throw new IllegalArgumentException("password must contain at least 8 characters");
        }
        System.out.println("password accepted");
        sc.close();
    }
}
