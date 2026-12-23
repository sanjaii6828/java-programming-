class employ{
    void calbonus(double salary){
        System.out.println("employee salary");
    }
}class manager extends employ{
    @Override
    void calbonus(double salary) {
        double bonus =(salary*15)/100;
        System.out.println("salary: "+salary);
        System.out.println("Manager bonus: "+bonus);
    }
}
public class practice3 {
    public static void main(String[] args) {
        manager m=new manager();
        m.calbonus(100000);

    }
}
