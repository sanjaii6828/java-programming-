import java.util.Scanner;
public class areaofrectangle {
    static double rec(float len, float brea) {
        double areaofrec = len * brea;
        return areaofrec;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float len = sc.nextInt();
        float brea = sc.nextInt();
        System.out.println(rec(len, brea));
        sc.close();
    }
}
