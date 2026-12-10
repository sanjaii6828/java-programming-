import java.util.Scanner;
public class dousingsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("__Menu__");
            System.out.println("1.fruit");
            System.out.println("2.rice");
            System.out.println("3.water");

            choice = sc.nextInt();
        }while(choice!=0);
        System.out.println("Program exited");
        sc.close();
    }
}
