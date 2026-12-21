public class employeeconst {
    String empname;
    int id;
    double salary;
    employeeconst(){
        empname="mohan";
        id=101;
        salary=45000;
    }
    void display(){
        System.out.println(empname);
        System.out.println(id);
        System.out.println(salary);
    }
    public static void main (String[] args){
        employeeconst s1=new employeeconst();
        s1.display();
    }
}
