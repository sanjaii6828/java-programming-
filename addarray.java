import java.util.Scanner;
public class addarray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter row:");
        int row =sc.nextInt();
        System.out.print("enter columns:");
        int col =sc.nextInt();
        int[][] a =new int[row][col];
        int[][] b =new int[row][col];
        int[][] c =new int[row][col];
        System.out.println("enter 1st matrics:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                a[i][j]=sc.nextInt();
            }System.out.println();
        }
        System.out.println("enter 2nd matrics:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                b[i][j]=sc.nextInt();
            }System.out.println();
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                c[i][j]=a[i][j]+b[i][j];
            }System.out.println();
        }
        System.out.println("add operation:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(c[i][j]+ " ");
            }System.out.println();
        }
        sc.close();
    }
}
