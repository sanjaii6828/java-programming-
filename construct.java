public class construct {
    String name;
    int age;
    //using this key word
    construct(String name,int age){
        this.name=name;
        this.age=age;
    }void display(){
        System.out.println(name);
        System.out.println(age);
    }public static void main(String[] args){
        construct s1=new construct("abc",34);
        s1.display();
    }
}

