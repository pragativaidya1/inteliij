package ConditionalStatement_pkg;
import java.util.Scanner;

public class ProfitLoss {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter  cost price: ");
            double costprice = sc.nextDouble();

            System.out.println("Enter Selling  price: ");
            double sellingprice = sc.nextDouble();
            sc.close();

            double profit= sellingprice - costprice;
            if(profit >0){
                System.out.println("Profit of Rs" + profit);
            }
            else if(profit <0){
                System.out.println("Loss of Rs" + profit);
            }else {
                System.out.println("No profit, no loss");
   }


}
    }

