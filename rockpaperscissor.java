import java.util.Random;
import java.util.Scanner;
public class rockpaperscissor {
    static int computerchoice(){
        Random r = new Random();
        int com =r.nextInt(3)+1;
        System.out.println("com choice:"+ com);
        return com;
    }
    static String getchoice(int choice){
        if(choice==0)
            return"rock";
        else if(choice==1)
            return"paper";
        else
            return"scissor";
    }
    static void findwinner(int user,int computer){
        if(user==computer){
            System.out.println("its draw");
        }
        else if((user == 0 && computer==2)||(user == 1 && computer == 0)||(user == 2 && computer == 1)){
            System.out.println("you win");
        }
        else{
            System.out.println("computer win");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("0-rock");
        System.out.println("1-paper");
        System.out.println("2-scissor");
        System.out.println("Enter your choice:");
        int user = sc.nextInt();
        int com=computerchoice();
        if(user==0&&com==2){
            System.out.println("user win");
        }else if(user==1&&com==0){
            System.out.println("user win");
        }else if(user==2&&com==1){
            System.out.println("user win");
        }else if(user==0&&com==1){
            System.out.println("com win");
        }else if(user==1&&com==2){
            System.out.println("com win");
        }else if(user==2&&com==0){
            System.out.println("com win");
        }else if(user==2&&com==2){
            System.out.println("retry");
        }else if(user==1&&com==1){
            System.out.println("retry");
        }else if(user==0&&com==0){
            System.out.println("retry");
        }
        else{
            System.out.println("enter num from 0-2");
        }
        sc.close();
    }
}




