class employee1{
    int marks=100;
    double salary=11111.00;
    void displaydetails(){
        System.out.println("Mark: "+marks);
        System.out.println("Salary: "+salary);
    }
}class employee2 extends employee1{
    void emp2(){
        System.out.println("2nd employee details");
    }

}class employee3 extends employee1{
    void emp3(){
            System.out.println("3rd employee details");
    }        

}
public class hierarchic {
    public static void main(String[] args) {
        employee2 s1=new employee2();
        employee3 s2=new employee3();
        s1.emp2();
        s1.displaydetails();
        s2.emp3();
        s2.displaydetails();
    }
}
    

