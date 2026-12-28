import java.util.Scanner;
public class file10 {
    static void checkage(int age) throws Exception{
        if(age<18){
            throw new Exception("Not eligible for vote");
        }
        System.out.println("Eligible for vote");
    }public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age: ");
        int age =sc.nextInt();
        try{
            checkage(age);
        }catch(Exception e){
            System.out.print("Error");
        }
        sc.close();
    }
}
