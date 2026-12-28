import java.util.Scanner;
import java.nio.InvalidMarkException;
import java.util.*;
class InvalidMarksException extends Exception{
    public InvalidMarksException (String Message){
        super(Message);
    }
}
public class file13 {
    static void student(int mark) throws InvalidMarksException {
        if(mark<0){
            throw new InvalidMarksException("Invalid user mark ");
        }else if(mark>100){
            throw new InvalidMarksException("Error: cannot mark greater than 100");
        }
        else if(mark<30){
            System.out.println("Failed");
        }else{
            System.out.println("Passed");
        } 
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter mark: ");
        int mark=sc.nextInt();
        try{
            student(mark);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
