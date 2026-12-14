import java.util.Scanner;
public class threeduserarray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter rows:");
        int row =sc.nextInt();
        System.out.print("enter columns:");
        int col =sc.nextInt();
        System.out.print("enter blocks:");
        int block =sc.nextInt();
        int[][][] arr =new int[row][col][block];
        System.out.println("enter array elements:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                for(int k=0;k<block;k++){
                    arr[i][j][k]=sc.nextInt();
                }
                System.out.println();
            }System.out.println();
        }for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                for(int k=0;k<block;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }System.out.println("next block");
        }
        sc.close();

    }
}
