public class bankingapp {
private double balance;
public void deposit(double amount){
    if(amount>0){
        balance=balance+amount;
        System.out.println("current balance: "+balance);
    }else{
        System.out.println("invalid amount");
    }
}    
public void withdraw(double amount){
    if(amount>0 && amount<=balance){
        balance =balance-amount;
        System.out.println("withdrawl amount: "+amount);
    }else{
        System.out.println("insufficient balance");
    }
}
public void checkbalance(){
    System.out.println("final balance: "+balance);
}
public static void main(String[] args) {
    bankingapp s1 =new bankingapp();
    s1.deposit(10000);
    s1.withdraw(0.1);
    s1.checkbalance();
}
}
