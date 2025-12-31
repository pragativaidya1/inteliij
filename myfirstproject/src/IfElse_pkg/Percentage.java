package IfElse_pkg;
import java.util.Scanner;

public class Percentage {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter  any 3 numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if(a<0 || b<0 || c<0)
                System.out.println("Invalid input cannot accepet negative values");
            else if (a>b && a>c)
                System.out.println("a is greatest");

            else if (b>a && b>c)
                System.out.println("b is greatest");

            else if (c>a && c>b)
                System.out.println("c is greatest");

            else if (a==b && a>c)
                System.out.println("a and b are greatest");

            else if (a==c && a>b)
                System.out.println("a and c are greatest");

            else if (b==c && b>a)
                System.out.println("c and b are greatest");

            else
                System.out.println("no number is largest all are same");




    }
}
