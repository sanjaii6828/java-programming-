class Box<T>{
    T value;
    Box(T value){
        this.value=value;
    }
    void display(){
        System.out.println("value: "+value);
    }
}
public class generics1 {
    public static void main(String[] args) {
        Box<Integer> ob1=new Box<>(100);
        Box<String> ob2=new Box<>("java");
        Box<Double> ob3=new Box<>(100.00);
        ob1.display();
        ob2.display();
        ob3.display();
    }    
}
