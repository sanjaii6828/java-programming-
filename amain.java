class Shape{
    void calculatearea(){
        System.out.println("calculate area of shape");
    }
}class Circle extends Shape{
    double r;
    Circle(double r){
        this.r=r;
    }
    @Override
    void calculatearea(){
        double area=Math.PI*r*r;
        System.out.printf("Circle Area: %.2f\n",area);
    }
}class Rectangle extends Shape{
    double l;
    double b;
    Rectangle(double l,double b){
        this.l=l;
        this.b=b;
    }
    @Override
    void calculatearea(){
        double area=l*b;
        System.out.println("Rectangle Area: "+area);
    }
}class Triangle extends Shape{
    double b;
    double h;
    Triangle(double b,double h){
        this.b=b;
        this.h=h;
    }
    @Override
    void calculatearea(){
        double area=0.5*b*h;
        System.out.println("Triangle Area: "+area);
    }
}
public class amain {
    public static void main(String[] args){
        Shape s1=new Circle(7);
        Shape s2=new Rectangle(3,4);
        Shape s3=new Triangle(5, 7);
        s1.calculatearea();
        s2.calculatearea();
        s3.calculatearea();
    }
}
