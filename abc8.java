import java.util.Scanner;
public class abc8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age: ");
        int age = sc.nextInt();
        if (age>=18){
            System.out.println("eligible for vote");
            if (age>=60){
                System.out.println("citizen");
            }else{
                System.out.println("not citizen");
            }
        }else{
            System.out.println("not eligible for vote");
        }
        sc.close();       
    }
}
