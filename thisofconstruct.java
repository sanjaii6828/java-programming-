public class thisofconstruct {
    String name="abc";
    void display(){
        System.out.println(name);
    }void show(thisofconstruct s){
        s.display();
    }void calldisplay(){
        show(this);
    }public static void main(String[] args) {
        thisofconstruct s1=new thisofconstruct();
        s1.calldisplay();
    }
}
