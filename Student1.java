public class Student1 {
    String name;
    int rollno;
    int mark;
    void displayname(){
        System.out.println(name);
    }void displayrollno(){
        System.out.println(rollno);
    }void displaymark(){
        System.out.println(mark);
    }public static void main(String[] args){
        Student1 s1 =new Student1();
        s1.name="sanjay";
        s1.displayname();
        Student1 s2 =new Student1();
        s2.rollno=80;
        s2.displayrollno();        
        Student1 s3 =new Student1();
        s3.mark= 100;
        s3.displaymark();


    } 
}
