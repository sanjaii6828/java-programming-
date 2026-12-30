import java.util.*;
public class set3 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        ArrayList<String> std=new ArrayList<String>();
        std.add("Akil");
        std.add("Arun");
        std.add("Bala");
        std.add("Bob");
        System.out.println(std);
        Iterator<String> n =std.iterator();
        while(n.hasNext()){
            String name=n.next();
            if(name.equals("Akil")){
                n.remove();
            }
        }
        System.out.println("Updated std list: "+std);
        sc.close();
    }
}
