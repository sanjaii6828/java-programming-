public class Student {
    String name;
    static void changeName(Student s){
        s.name="xyz";
    }public static void main(String[] args) {
        Student s1=new Student();
        s1.name="abc";
        System.out.println(s1.name);
        changeName(s1);
        System.out.println(s1.name);
    }
}
