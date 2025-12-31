package while_pkg;
import java.util.Scanner;

public class Pronic1 {

        public static void main(String[] args)
        { int num;
            Scanner scanner = new Scanner( System.in);
            System.out.println("Enter any num");
            num = scanner .nextInt();
            int n = (int) Math .sqrt (num);
            if (n*(n+1)==num)
                System.out.println ("pronic");
            else
                System.out.println(" not a pronic num");

    }
}
