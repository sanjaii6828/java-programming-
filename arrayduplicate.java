import java.util.*;
public class arrayduplicate {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int row =sc.nextInt();
        int[] arr =new int[row];
        for(int i=0;i<row;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<row;i++){
            for(int j=i+1;j<row;j++){
                if (arr[i]==arr[j]){
                    System.out.print(arr[i]+" ");
                    
                }
            }
        }
        sc.close();
    }
}
