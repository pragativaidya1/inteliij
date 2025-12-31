package Array_pkg;
import java.util.Scanner;

public class Found {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number of elements in the array: ");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.println("Enter the elements in the array: ");
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();

            }
            System.out.println("Enter the element to be found: ");
            int index = sc.nextInt();
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (arr[i] == index) {
                    found = true;
                    System.out.println("Element found at index " + i);
                    break;
                }
            }
            if (!found) {
                System.out.println("Element not found");
            }


        }
}
