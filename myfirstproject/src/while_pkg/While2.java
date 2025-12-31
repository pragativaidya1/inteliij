package while_pkg;
import java.util.Scanner;
public class While2 {

        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter any num ");
            int num = scan.nextInt();
            int sum = 0,r;
            while (num !=0)
            {
                r = num % 10;
                sum=sum + r;
                num = num / 10;

            }
            System.out.println("sum is "+sum);
}
    }

