class parent{
    void display(){
        System.out.println("parent class method");
    }
}class child extends parent{
    @Override
    void display(){
        super.display();
        System.out.println("children play a game");
    }
}
public class keywordsuper {
    public static void main(String[] args) {
        child c=new child();
        c.display();
    }
}


