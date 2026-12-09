import java.util.Scanner;
public class electricitybill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter unit: ");
        int unit = sc.nextInt();
        double bill;
        if (unit<0){
            System.out.println("Invalid unit");
        }else if (unit<=100) {
            bill = unit * 1.5;
            System.out.println("bill: "+ bill);
        }else if (unit<=200){
            bill = unit * 2.0;
            System.out.println("bill: "+ bill);
        }else if (unit<=300){
            bill = unit * 3.0;
            System.out.println("bill: "+ bill);
        }else{
            bill = unit * 5.0;
            System.out.println("bill: "+ bill);
        }
        sc.close();
    }
}
