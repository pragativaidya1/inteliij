package Array1_pkg;
import java.util.*;

public class Arr {
    
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println(" how many element ?");
            int size = scan.nextInt();
            int arr[] = new int[size];
            System.out.println("enter array ");
            for (int i = 0; i < size; i++)
                arr[i] = scan.nextInt();
            {

                System.out.println("Array is ");
                for (int i = 0; i < size; i++)
                {
                    System.out.println(arr[i]);

                }
   }
    }
}
