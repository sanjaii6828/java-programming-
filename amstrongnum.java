import java.util.Scanner;
public class amstrongnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num");
        int n =sc.nextInt();
        int original = n;
        int temp = n;
        int sum = 0;
        int count = 0;
        if (n<0){
            System.out.println("Not an arms num");
        }else{
            do{
                count++;
                temp=temp/10;
                }while(temp!=0);
                temp=n;
            while(temp!=0){
                int digits=temp%10;
                sum=sum+(int) Math.pow(digits, count);
                temp=temp/10;

            }
            if (sum == original){
                System.out.println("arms no");

            }else{
                System.out.println("not arms no");
            }    
        }sc.close();
    }
}
