public class recursive {
    static void display(){
        System.out.println("hello");
        display();
        return;
    }public static void main(String[] args){
        display();
    }
}
