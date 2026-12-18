public class arithmethod {
    static int arithmetic(int n,int m){
        int a=n+m;
        return a;
    }static int arithmeti(int n,int m){
        return n-m;
    }static int arithmet(int n,int m){
        int c=n*m;
        return c;
    }static int arithme(int n,int m){
        int d=n/m;
        return d;
    }    
    public static void main(String[] args) {
        int n=12;
        int m=4;
        System.out.println(arithmetic(n,m));
        System.out.println(arithmeti(n,m));
        System.out.println(arithmet(n,m));
        System.out.println(arithme(n,m));
    }
}
