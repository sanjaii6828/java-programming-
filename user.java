import java.util.Scanner;
public class user {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your money:");
        long money = sc.nextLong();
        System.out.println("java is a high level language: ");
        boolean java = sc.nextBoolean();
        System.out.println("enter your grade: ");
        char g = sc.next().charAt(0);
        System.out.println(money);
        System.out.println(java);
        System.out.println(g);
        sc.close();
    }

}
