import java.util.Scanner;
public class nestedifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks: ");
        int m = sc.nextInt();
        if (m >=35){
            System.out.println("pass");
            if (m==100){
                System.out.println("excellent");
            } else{
                System.out.println("good");
            }   
        }else{
            System.out.println("fail");
        }
        sc.close();
        

    }
    
}
