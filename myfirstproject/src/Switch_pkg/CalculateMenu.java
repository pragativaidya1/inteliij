package Switch_pkg;
import java.util.Scanner;
public class CalculateMenu {


        public static void main(String[] args) {
            System.out.println("1.Dosa\n2.Idli\n3.Samosa");
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            System.out.println("Enter number of plates:");
            int num = sc.nextInt();
            int cost;

            switch (choice) {
                case 1:
                    System.out.println("-----Dosa------");
                    cost = 100 * num;
                    System.out.println("Total cost: " + cost);
                    System.out.println("Order placed for " + num + " plates of Dosa.");
                    break;
                case 2:
                    System.out.println("-----Idli------");
                    cost = 150 * num;
                    System.out.println("Total cost: " + cost);
                    System.out.println("Order placed for " + num + " plates of Idli.");
                    break;
                case 3:
                    System.out.println("-----Samosa------");
                    cost = 130 * num;
                    System.out.println("Total cost: " + cost);
                    System.out.println("Order placed for " + num + " plates of Samosa.");
                    break;
                default:
                    System.out.println("OOps!!! you entered an Invalid input");
 }
    }
}
