import java.util.Scanner;
public class abc5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number1:");
        System.out.println("enter number2: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        if (n1>n2){
            System.out.println("num1 is greater");
        }else{
            System.out.println("num2 is greater");
        }
        sc.close();
    }
}
