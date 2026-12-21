public class thisconstruct {
    int a;
    int b;
    void add(){
        a=10;
        b=20;
        System.out.println(a+b);
    }void display(){
        System.out.println("Calling add method.");
        this.add();
    }public static void main(String[] args){
        thisconstruct s1=new thisconstruct();
        s1.display();  
    }
}
