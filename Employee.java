public class Employee {
    int salary;
    //static method
    static void displaycompany(){
        System.out.println("Google,microsoft,etc,.");
    }//instance method
    void displaysalary(){
        System.out.println("employee salary:" + salary);
    }
    public class Main{
        public static void main(String[] args){
            //call static method
            Employee.displaycompany();
            //instance method
            Employee s1 = new Employee();
            s1.salary=85000;
            s1.displaysalary();
        }
    }

}
