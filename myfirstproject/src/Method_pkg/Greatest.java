package Method_pkg;
import java.util.Scanner;

public class Greatest {

        public int getGreatest(int a, int b, int c) {
            if (a >= b && a >= c) {
                return a;
            } else if (b >= a && b >= c) {
                return b;
            } else {
                return c;
            }
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.println("enter the numbers:");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            Greatest greatest = new Greatest();

            System.out.println("Greatest number is: " + greatest.getGreatest(a,b,c));
        }
    }

