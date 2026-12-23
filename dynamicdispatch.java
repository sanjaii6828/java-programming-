class payment{
    void pay(String mode, double amount){
        System.out.println("paying: "+amount+ "via"+mode);
    }
}class Upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("zero fee upi "+amount+" "+mode);
    }
}
public class dynamicdispatch {
public static void main(String[] args) {
    payment m=new Upipayment();
    m.pay("Gpay",1200.50);
}
}
