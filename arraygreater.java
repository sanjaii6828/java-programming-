
import java.util.*;
public class arraygreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter row:");
        int row =sc.nextInt();
        System.out.print("enter col:");
        int col =sc.nextInt();
        int[][] arr =new int[row][col];
        System.out.println("enter array element:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }int max=arr[0][0];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(max<arr[i][j]){
                    max=arr[i][j];
                }
            }
        }
        System.out.println("greater element:"+ max);
        sc.close();
    }
}


