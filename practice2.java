class vehicles{
    void start(){
        System.out.println("vehicle sound system.");
    }
}class car extends vehicles{
    @Override
    void start(){
        System.out.println("car horn system");
    }
}class bike extends vehicles{
    @Override
    void start(){
        System.out.println("bike horn system");
    }
}class bus extends vehicles{
    @Override
    void start(){
        System.out.println("bus horn system");
    }
}
public class practice2 {
    public static void main(String[] args) {
        car c=new car();
        c.start();
    }
}
