import java.util.Scanner;
public class abc6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your num1: ");
        System.out.println("enter your num2: ");
        System.out.println("enter your num3: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        if (num1>num2 ){
            if(num1>num3){
               System.out.println("num1 is greater");
            }
        }
        else if (num2>num3){
            if(num2>num1){
                System.out.println("num2 is greater");
            }
        }
        else{
            System.out.println("num3 is greater");
        }
        sc.close();
    }
}
