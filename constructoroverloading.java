public class constructoroverloading {
    String name;
    int age;
    double mark; 
    constructoroverloading(){
        name="unknown ";
        age=0;
        mark=0.0;
    }constructoroverloading(String n){
        name=n;
        age=20;
        mark=85.8;
    }constructoroverloading(String n,int a){
        name=n;
        age=a;
        mark=85.8;
    }constructoroverloading(String n,int a,double b){
        name=n;
        age=a;
        mark=b;
    }void display(){
        System.out.print(name);
        System.out.println(age);
        System.out.println(mark);
    }public static void main(String[] args){
        constructoroverloading s1=new constructoroverloading();
        constructoroverloading s2=new constructoroverloading("mohan ");
        constructoroverloading s3=new constructoroverloading("arun ",18);
        constructoroverloading s4=new constructoroverloading("vicky ",19 ,99.5);
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
