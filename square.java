public class square {
    static int squr(int n){
        int m=(int) Math.sqrt(n);
        return m;
    }public static void main(String[] args) {
        int n=25;
        int result=squr(n);
        System.out.println(result);
    }
}
