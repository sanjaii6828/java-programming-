import java.util.Scanner;
public class file11 {
    static void divide(int num1, int num2) throws Exception{
        if(num2==0 ){
            throw new Exception("Error: cannot divided by zero");
        }
        double c=num1/num2;
        System.out.printf("divided value: %.2f\n",c);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter num one: ");
        int num1=sc.nextInt();
        System.out.print("Enter num two: ");
        int num2=sc.nextInt();
        try{
            divide(num1,num2);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
