import java.util.Scanner;
import java.util.*;
class InsufficientException extends Exception{
    InsufficientException (String Message){
        super(Message);
    }
}
public class file12 {
    static void Checkbalance(double a,double b) throws InsufficientException{
        if(a<0){
            throw new InsufficientException("enter the valid amount");
        }if(b<=0){
            throw new InsufficientException("Invalid withdrawal amount");
        }
        if(b>a){
            throw new InsufficientException("Insufficient balance");
        }
        double c=a-b;
        System.out.println(c);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter balance: ");
        double a=sc.nextDouble();
        System.out.println("Enter withdrawal amont");
        double b=sc.nextDouble();
        try{
            Checkbalance(a,b);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
