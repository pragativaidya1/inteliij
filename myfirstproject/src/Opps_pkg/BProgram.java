package Opps_pkg;
import java.util.Scanner;
public class BProgram {
    public static void main(String[]args){
        double balance,amt;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  the balance:");
        balance= sc.nextDouble();

        Banking Bk=new Banking();
        Bk.setBalance(balance);
        System.out.println("1.withdraw 2.deposit");
        int n = sc.nextInt();
        if (n==1){
            System.out.println("enter amount:");
            amt= sc.nextInt();
            Bk.withDraw(amt);
        }
        else
        {
            System.out.println("enter the amount:");
            amt= sc.nextInt();
            Bk.deposit(amt);
        }
        System.out.println("balance is :" + Bk.getBalance());


    }
}
