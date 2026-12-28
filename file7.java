import java.util.Scanner;
import java.util.*;
public class file7 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your balance amount: ");
        double balance=sc.nextDouble();
        if(balance<0){
            throw new IllegalArgumentException("enter the valid amount");
        }
        System.out.print("Enter your withdrawal amount: ");
        int withdrawal=sc.nextInt();
        if(withdrawal<=0){
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if(withdrawal>balance){
            throw new IllegalArgumentException("Insufficient balance");
        }
        double c=balance-withdrawal;
        System.out.println("withdrawal successfully");
        System.out.printf("Remaining balance: %.2f\n",c);
        sc.close();
    }
}
