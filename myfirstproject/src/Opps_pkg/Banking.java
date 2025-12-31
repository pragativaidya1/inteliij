package Opps_pkg;

public class Banking {
     private double balance;

    public void setBalance(double balance) {
        this.balance=balance;
    }
    public void withDraw(double amount){
        balance= balance-amount;

    }
    public void deposit(double amount){

        balance=balance+amount;
    }
    public double getBalance(){
        return balance;

    }
}
