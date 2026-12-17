public class passbyvalue {
    static void change(int x){
        x=20;
        System.out.println(x);
    }public static void main(String[] args) {
        int a=10;
        System.out.println(a);
        change(a);
        System.out.println(a);
    }
}
