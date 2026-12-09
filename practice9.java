import java.util.Scanner;
public class abc9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your amount: ");
        double a = sc.nextDouble();
        System.out.println("enter membership type(Premium/regular): ");
        String m = sc.next();
        if (a>=5000){
            if (m =="Premium"){
                System.out.println( "you will get 20% discount " +(a*20/100));
            }
            else if (m =="regular"){
                System.out.println( "you will get 10% discount " +(a*10/100));
            }
        }else if (a>2000){
            System.out.println("you will get 5% discount " +(a*5/100));    
        }
        sc.close();

    }
}
