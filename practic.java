import java.util.*;
class BooksNotAvailableException extends Exception{
    public  BooksNotAvailableException(String Message){
    super(Message);
    }
}
public class practic {
    static void books(int a)throws BooksNotAvailableException{
        int b=30;
        if(a>b){
            throw new BooksNotAvailableException("Invalid book");
        }else if(a==0||a<0){
            throw new IllegalArgumentException("enter num greater than one.");
        }else{
            int c=b-a;
            System.out.println("Remaining books: "+c);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        try{
            books(a);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println(e);
        }
        sc.close();
    }
}
