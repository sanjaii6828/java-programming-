class parent{
    void display(){
        System.out.println("parent class method");
    }
}class child extends parent{
    @Override
    void display(){
        System.out.println("children play a game");
    }
}class subchild extends parent{
    @Override
    void display(){
        System.out.println("also play a game");
    }
}
public class override {
    public static void main(String[] args) {
        child c=new child();
        c.display();
        subchild s=new subchild();
        s.display();
    }
}
