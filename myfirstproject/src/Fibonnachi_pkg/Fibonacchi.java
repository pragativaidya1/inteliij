package Fibonnachi_pkg;
import java.util.Scanner;

public class Fibonacchi {
        public static void main(String[] args) {
            int a=0;
            int b=1;
            System.out.println("Fibonacci series : "  );
            System.out.print(a + " " + b + " ");
            for (int i=3; i<=10; i++) {
                int temp=a+b;
                System.out.print(temp +  "  ");
                a=b;
                b=temp;
  }
    }
}
