import java.util.*;
public class collection5 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        LinkedList<String> movie=new LinkedList<>();
        for(int i=0;i<5;i++){
            movie.add(sc.nextLine());
        }
        System.out.println("Display all movies: "+movie);
        sc.close();
        movie.addFirst("Ramayana");
        movie.addLast("Doomsday");
        System.out.println(movie);
        System.out.println(movie.peek());
        System.out.println(movie.poll());
        movie.remove("Doomsday");
        System.out.println(movie);
    }
}
