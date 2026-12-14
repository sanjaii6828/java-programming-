import java.util.Scanner;
public class arraytransport {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter row:");
        int row=sc.nextInt();
        System.out.println("enter col:");
        int col=sc.nextInt();
        int[][] matrix = new int[row][col];
        int[][] transpose =new int [col][row];
        System.out.println("matrix");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                matrix[i][j]=sc.nextInt();
            }System.out.println();
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(matrix[i][j]+" ");
            }System.out.println();
        }//transpose the original matrix
        System.out.println("transpose:");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                transpose[j][i] =matrix[i][j];
            }System.out.println();
        }        
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(transpose[i][j]+" ");
            }System.out.println();
        }
        sc.close();
    }
}
