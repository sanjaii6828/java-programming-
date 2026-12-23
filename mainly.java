class Employee{
    String name;
    public Employee(String name){
        this.name=name;
    }void calculatesalary(){
        System.out.println(0.0);
    }
}class Fulltimeemployee extends Employee{
    double salary;
    double bonus;
    Fulltimeemployee(String name,double salary, double bonus){
        super(name);
        this.salary=salary;
        this.bonus=bonus;
    }@Override
    void calculatesalary(){
        System.out.println("Employee name: "+name);
        System.out.println("Employee Type: Full time");
        System.out.println("Total salary: "+(salary+bonus));
    }
}class parttimeemployee extends Employee{
    double hour;
    double salary;
    parttimeemployee(String name ,double hour ,double salary){
        super(name);
        this.hour=hour;
        this.salary=salary;
    }
    @Override
    void calculatesalary(){
        System.out.println("Employee name: "+name);
        System.out.println("Employee Type: Part time");
        System.out.println("Total salary: "+(hour*salary));
    }
}
public class mainly {
    public static void main (String[] args){
        Fulltimeemployee s1=new Fulltimeemployee("arun",4000.0,1000.0);
        Employee s2=new parttimeemployee("ram", 20.2, 1000.0);
        s1.calculatesalary();
        System.out.println();
        s2.calculatesalary();
    }
}
