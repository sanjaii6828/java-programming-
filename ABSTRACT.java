abstract class onlinepay{
    int accountno;
    //constrctor
    onlinepay(int accountno){
        this.accountno=accountno;
    }
    abstract void payment();
    
}class upipay extends onlinepay{
    String type;
    upipay(String type){
        super(961890);
        this.type=type;
    }

    @Override
    void payment(){
        System.out.println("account no: "+accountno);
        System.out.println("account type: "+type);
    }
}    
class creditcard extends onlinepay{
    String type;
    creditcard(String type){
        super(961890);
        this.type=type;
    }
    @Override
    void payment(){
        System.out.println("Account no: "+accountno);
        System.out.println("Creditcard type: "+type);
    }
}class netbanking extends onlinepay{
    String bankname;
    netbanking(String name){
        super(961890);
        this.bankname=name;
    }
    @Override
    void payment(){
        System.out.println("Account no: "+accountno);
        System.out.println("Bank name: "+bankname);
    }
}
public class ABSTRACT {
    public static void main(String[] args) {
        onlinepay p=new upipay("major");
        onlinepay a=new creditcard("premium");
        onlinepay m=new netbanking("indianbank");
        p.payment();
        a.payment();
        m.payment();
    }
}

