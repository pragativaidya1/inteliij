package Array1_pkg;
import java.util.*;
public class Searching {

        public int getIndex(int arr[], int item) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == item) {
                    return i;
                }
            }
            return -1;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the size of Array:");
            Searching search = new Searching();
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.println("enter the elements of Array:");
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("enter the element to search:");
            int item = sc.nextInt();

            int index = search.getIndex(arr, item);

            if (index != -1) {
                System.out.println("Element " + item + " found at index " + index);
            } else {
                System.out.println("Element " + item + " not found in the array");
            }
        }

}
