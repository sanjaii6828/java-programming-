import java.util.*;
public class file2 {
    public static void main(String[] args) {
        double[] arr={10.0,20.0,30.0,40.0};
        try{
            double c=10/9;
            System.out.printf("%.2f\n",c);
            System.out.printf("%.2f\n",arr[3]);
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invaid Array Index");
        }
        System.out.println("program completed");
    }
}
