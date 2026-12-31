import java.util.function.Consumer;
public class lamda4 {
    public static void main(String[] args) {
        Consumer<Integer> check=num->{
            if(num%2==0){
                System.out.println("Even");
            }else{
                System.out.println("Odd");
            }
        };
        check.accept(5);
    }
}
