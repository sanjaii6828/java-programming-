class employee1{
    int marks=100;
    double salary=11111.00;
    void displaydetails(){
        System.out.println("Mark: "+marks);
        System.out.println("Salary: "+salary);
    }
}class employee2 extends employee1{

}class employee3 extends employee2{

}
public class multilevel {
    public static void main(String[] args) {
        employee2 s1=new employee2();
        employee3 s2=new employee3();
        s1.displaydetails();
        s2.displaydetails();
    }
}
