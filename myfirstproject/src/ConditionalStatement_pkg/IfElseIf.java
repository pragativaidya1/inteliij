package ConditionalStatement_pkg;
import java.util.Scanner;

public class IfElseIf {
    public static void main(String[] args) {

        int n;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any number: ");
        n = scanner.nextInt();

        if(n > 0)
            System.out.println("Pos");
        else if(n < 0)
            System.out.println("Neg");
        else
            System.out.println("zero");


    }

}


