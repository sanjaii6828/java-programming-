import java.util.*;
public class file3 {
    public static void main(String[] args) {
        int totalamount =5000;
        int quantity=2;
        try{
            System.out.println("Order process started");
            try{
                int price=totalamount/quantity;
                System.out.println(price);
            }
            catch(ArithmeticException e){
                System.out.println("Error: quantity cannot be zero");
            }
            System.out.println("Order details checked");
            int[   ] order ={12,13,14,15};
            System.out.println(order[3]);
        }
        catch(Exception e){
            System.out.println("Error: unable to process the order");
        }
        System.out.println("Application completed");
    }
}

