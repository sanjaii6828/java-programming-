import java.util.function.BiFunction;
public class lamda2 {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> mul=(a,b) ->a*b;
        int result=mul.apply(10, 20);
        System.out.println(result);
    }
}
