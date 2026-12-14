import java.util.Scanner;
public class ARRAYMULTIPLE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter 1st mat row:");
        int row1 =sc.nextInt();
        System.out.print("enter 1st mat row::");
        int col1 =sc.nextInt();
        System.out.print("enter 12st mat row:");
        int row2 =sc.nextInt();
        System.out.print("enter 2st mat row:");
        int col2 =sc.nextInt();
        if(col1==row2){
            int[][] a =new int[row1][col1];
            int[][] b =new int[row2][col2];
            int[][] c =new int[row1][col2];
            System.out.println("enter 1st matrics:");
            for(int i=0;i<row1;i++){
                for(int j=0;j<col1;j++){
                    a[i][j]=sc.nextInt();
                }System.out.println();
            }
            System.out.println("enter 2nd matrics:");
            for(int i=0;i<row2;i++){
                for(int j=0;j<col2;j++){
                    b[i][j]=sc.nextInt();
                }System.out.println();
            }
            System.out.println("multiple operation:");
            for(int i=0;i<row1;i++){
                for(int j=0;j<col2;j++){
                    c[i][j]=0;
                    for(int k=0;k<col1;k++){
                        c[i][j]+=a[i][k]*b[k][j];
                    } 
                }System.out.println();
            }
            for(int i=0;i<row1;i++){
                for(int j=0;j<col2;j++){
                    System.out.print(c[i][j]+ " ");
                }System.out.println();
            }
        }else{
            System.out.println("invalid row & col for matrics multiplication operation.");
        }
        sc.close();
    }
}
