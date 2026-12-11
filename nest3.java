public class nest3 {
    public static void main(String[] args) {
        //upper half
        for (int i = 1; i <= 5; i++){
            //left stars
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            //middle spaces
            for (int j=1; j<=2*(5-i);j++){
                System.out.print(" ");
            }
            //right half
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //lower loop
        for (int i = 4; i >= 1; i--){
            //left stars
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            //middle spaces
            for (int j=1; j<=2*(5-i);j++){
                System.out.print(" ");
            }
            //right half
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }  
        
    }
}
