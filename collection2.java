import java.util.*;
public class collection2 {
    public static void main(String[] args) {
        List<String> items=new ArrayList<>();
        items.add("note");
        items.add("book");
        items.add("pen");
        items.add("pencil");
        items.add("eraser");
        items.add("bottle");
        System.out.println("Display elements: "+items);
        items.set(1,"books");
        System.out.println("Display elements: "+items);
        boolean val=false;
        if(items.contains("eraser")){
            val=true;
            System.out.println("Element exists: "+val);
        }else{
            System.out.println("Eloement not exists: "+val);
        }
        items.remove(3);
        System.out.println("Display elements: "+items);
    }
}
