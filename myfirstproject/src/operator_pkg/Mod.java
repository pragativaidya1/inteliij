package operator_pkg;
import java.util.Scanner;

public class Mod {

        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter any 4 digit number ");
            int num = scan.nextInt(); //4678

            int a = (num % 100) / 10;    //4678 % 100 = 78 / 10 = 7
            int b = (num / 100) % 10;     //4678 / 100 = 46 % 10 = 6
            int c = a + b;
            System.out.println("sum is " + c );
        }
    }



