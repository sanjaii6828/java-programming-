import java.util.function.Function;
public class lamda3 {
    public static void main(String[] args) {
        Function<Integer, Integer> calculate =num ->{
            int cube =num*num*num;
            return cube;
        };
        int result=calculate.apply(3);
        System.out.println(result);
    }
}
