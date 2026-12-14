import java.util.Scanner;
public class arrayuserin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter array size:");
        int n = sc.nextInt();
        int[] num = new int[n];
        System.out.print("enter "+n+" numbers:");
        for (int i=0;i<n;i++){
            num[i] =sc.nextInt();
        }
        System.out.print("Array elements are:");
        for(int i=0;i<n;i++){
            System.out.println(num[i]);
        }
        sc.close();

    }
}
