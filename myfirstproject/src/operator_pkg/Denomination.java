package operator_pkg;
import java.util.Scanner;

public class Denomination {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any amount: ");
        int amount = scanner.nextInt();
        scanner.close();

        int[] denominations = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Denominations:");
        for (int denomination : denominations) {
            int count = amount / denomination;
            amount %= denomination;
            System.out.println(denomination + " x " + count);
        }
    }
}







