import java.io.*;

public class file1 {
    public static void main(String[] args) {
        int a=10;
        int b=0;        
        try{
            double c=a/b;
            System.out.println(c);
        }
        catch(ArithmeticException o){
            System.out.println("cannot divide by zero");
        }
    }
}
