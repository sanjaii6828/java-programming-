public class generics2 {
public static <T> void display(T value){
System.out.println("value: "+value);
}
public static void main(String[] args) { display(100);display("javac");display(45.37);display('A');
}    
}
