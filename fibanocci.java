import java.util.Scanner;
public class fibanocci {
    static int display(int n){
        if(n<=1){
            return n;
        }    
        return display(n-1)+display(n-2);
    }public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print(display(i)+" ");
        }sc.close();
    }
}
