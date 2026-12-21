class accessmodifie {
    int salary =90000;
    final int age=22;
    protected String dept="IT";
    public String name="doom";
    public void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
        System.out.println(dept);
    }
}public class accessmodifies {    
    public static void main(String[] args) {
        accessmodifie s1=new accessmodifie();
        s1.display();
        System.out.println("name: "+s1.name); 
        System.out.println("age: "+s1.age); 
        System.out.println("salary: "+s1.salary); 
        System.out.println("dept: "+s1.dept); 
    }
}
