class ADD{
    int add(int a, int b){
        return (a+b);
    }int add(int a, int b, int c){
        return (a+b+c);
    }double add(Double a, Double b){
        return (a+b);
    }double add(int a, double b){
        return  a + b;
    }double add(double a, int b){
        return (a+b);
    }
}
public class compiletime {
    public static void main(String[] args) {
        ADD a=new ADD();
        System.out.println(a.add(2,3));
        System.out.println(a.add(2,3,4));
        System.out.println(a.add(2.2,2.3));
        System.out.println(a.add(2,3.2));
        System.out.println(a.add(2.2,3));
    }
}
