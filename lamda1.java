import java.util.ArrayList;
public class lamda1 {
    public static void main(String[] args) {
        ArrayList<String> name= new ArrayList<String>();
        name.add("Arun");
        name.add("kumar");
        name.add("Raj");
        name.add("mohan");
        name.forEach(a-> System.out.println(a));
        
    }
}
