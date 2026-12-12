public class arraymethods {
    public static void main(String[] args) {
        //method 1
        int[] a = {10,20,30};
        System.out.println("method 1");
        for (int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
        //method 2
        int[] num;
        num = new int[3];
        num[0]=100;
        num[1]=200;
        num[2]=300;
        System.out.println("method 2");
        int i=0;
        while(i<num.length){
            System.out.println(num[i]);
            i++;
        }
    }
}
