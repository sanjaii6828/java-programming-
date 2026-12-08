public class logic{
    public static void main(String[] args) {
        int a=10;
        int b=20;
        Boolean c=a<b && a>b;
        Boolean d=a<b || a>b;
        Boolean e=!(a<b);
        System.out.println("a<b && a>b: "+ c);
        System.out.println("a<b || a>b: "+ d);
        System.out.println("!(a<b): "+ e);
    }
}