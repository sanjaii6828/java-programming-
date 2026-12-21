public class parameterconstructor {
    String name;
    int age;
    parameterconstructor(String n,int a){
         name=n;
         age=a;
    }void display(){
        System.out.print(name);
        System.out.println(age);
    }
    public static void main(String[] args) {
        parameterconstructor s1=new parameterconstructor("df ",76);
        parameterconstructor s2=new parameterconstructor("gd ",43);
        s1.display();
        s2.display();
        
    }
}
