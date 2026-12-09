import java.util.Scanner;
public class abc4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER NUMBER:");
        int num =sc.nextInt();
        if (num%2==0){
            System.out.println("even");
        
        }else{
            System.out.println("odd");
        }
        sc.close();
    }
}
