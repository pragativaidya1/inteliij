package Overloading_pkg;

public class BankAccount {
    public void calculateInterest(){
        System.out.println("ROI is 5% "); ;
    }
    public  void calculateInterest( float interest_rate){
        System.out.println("ROI is " + interest_rate + " %");
    }
    public void calculateInterest(float interest_rate, int year){
        System.out.println("ROI is " + interest_rate +"% and year is " + year );



    }
}
