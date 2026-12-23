class method{
    void total(int a,int b){
        int c=a+b;
        double d=c/2.0;
        System.out.println(c);
        System.out.println(d);
    }void total(int a,int b,int c){
        int f= a+b+c;
        double g=f/3.0;
        System.out.println(f);
        System.out.println(g);
    }double avg(int a,double b){
        return ((a+b)/2.0);
    }double avg(int a,int b,int c){
        return ((a+b+c)/3.0);
    }
}

public class practice1 {
    public static void main(String[] args){
        method m=new method();
        m.total(10,20);
        m.total(10,20,30);
        System.out.println(m.avg(10,20));
        System.out.println(m.avg(10,20,30));
    }
}
