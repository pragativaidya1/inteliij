package Overloading_pkg;

public class Program {
    public  static void main(String[]args){
        BankAccount account = new BankAccount();

        System.out.println("Default Interest Rate:");
        account.calculateInterest();

        System.out.println("\nCustom Interest Rate:");
        account.calculateInterest(7.5f);

        System.out.println("\nCustom Interest Rate and Year:");
        account.calculateInterest(8.2f, 5);
    }


}

