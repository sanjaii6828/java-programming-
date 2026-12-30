import java.util.*;
public class set1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> sub=new ArrayList<String>();
        for(int i=1;i<=5;i++){
            String m=sc.nextLine();
            sub.add(m);
        }
        ListIterator<String> itr = sub.listIterator();
        System.out.println("Forward: ");
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        
        System.out.println("Backword: ");
        while(itr.hasPrevious()){
            System.out.println(itr.previous());

        }    
        sc.close();
        
    }
}
