import java.util.*;
public class file9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the product quantity: ");
        int quantity=sc.nextInt();
        try{
            if(quantity<=0){
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }
            System.out.print("Enter the single product price: ");
            long productprice=sc.nextInt();
            long totalprice= productprice*quantity;
            System.out.println("Total product price: " + totalprice);
        }catch(IllegalArgumentException e){
            System.out.println("Error");
        }
        sc.close();
    }
}


