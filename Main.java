class payment{
    double amount;
    payment(double amount){
        this.amount=amount;
    }void processpayment(){
        System.out.println("Amount: "+amount);

    }
}class upipayment extends payment{
    upipayment(double amount){
        super(amount);
    }
    @Override
    void processpayment() {
        System.out.println("UPI Payment");
        super.processpayment();
        System.out.println("UPI payment completed successfully");
    }
}class creditcard extends payment{
    creditcard(double amount){
        super(amount);
    }
    @Override
    void processpayment() {
        System.out.println("Credit card Payment");
        super.processpayment();
        System.out.println("Credit card payment completed successfully");
    }
}class cashpayment extends payment{
    cashpayment(double amount){
        super(amount);
    }
    @Override
    void processpayment() {
        System.out.println("Cash Payment");
        super.processpayment();
        System.out.println("Cashbank payment completed successfully");
    }
}
public class Main {
    public static void main(String[] args) {
        payment p1=new upipayment(15000.0);
        payment p2=new creditcard(2500.0);
        payment p3=new cashpayment(500.0);
        p1.processpayment();
        System.out.println();
        p2.processpayment();
        System.out.println();
        p3.processpayment();
    }
}