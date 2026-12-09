import java.util.Scanner;
public class userinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("name: ");
        String name = sc.nextLine();
        System.out.println("age: ");
        int age = sc.nextInt();
        System.out.println("marks: ");
        Double marks =sc.nextDouble();
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        sc.close();
    }
}
