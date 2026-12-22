class employeee{
    String emp_id="emp101";
    String name="mohan";
    double salary=50000.00;
    void displaydetails(){
        System.out.println("Emp_id: "+emp_id);
        System.out.println("Nmame: "+name);
        System.out.println("Salary: "+salary);
        System.out.println();
    }
}
class manager extends employeee{

}class developer extends employeee{

}
public class inheritance {
    public static void main(String[] args) {
        manager s1=new manager();
        developer s2=new developer();
        System.out.println(" display manager details:");
        s1.displaydetails();
        System.out.println(" display developer details;");
        s2.displaydetails();
    }
}
