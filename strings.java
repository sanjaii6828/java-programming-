import java.util.*;
public class strings {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String c=sc.nextLine();
        String s=sc.nextLine();
        String a=new String(c);
        String b=new String(s);
        String d=a.concat(b);
        System.out.println(d);
        sc.close();
    }
}
