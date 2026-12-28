import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.*;
public class practice {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int price;
        int quantity;
        try{
            price=sc.nextInt();
            quantity=sc.nextInt();
            if(price<=0){
                throw new Exception("Invalid price");
            }else if(quantity<0){
                throw new Exception("Invalid quantity");

            }else if(quantity==0){
                throw new Exception("Please select at least one product.");
            }
            else{
                double totalprice=price*quantity;
                System.out.println(totalprice);
            }
        }
        catch(InputMismatchException e){
            System.out.println(e+" enter numbers only");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
