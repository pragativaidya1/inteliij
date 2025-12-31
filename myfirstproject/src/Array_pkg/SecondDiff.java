package Array_pkg;
import java.util.*;

public class SecondDiff {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of the array: ");
            int size = sc.nextInt();
            int[] arr = new int[size];

            System.out.println("Enter the elements of the array: ");
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }

            Arrays.sort(arr);

            int[] tempArr = new int[size];
            int j = 0;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] != arr[i + 1]) {
                    tempArr[j++] = arr[i];
                }
            }
            tempArr[j++] = arr[size - 1];

            if (j > 1) {
                System.out.println("First largest element is: " + tempArr[j - 1]);
                System.out.println("Second largest element is: " + tempArr[j - 2]);
            } else {
                System.out.println("First largest element is: " + tempArr[j - 1]);
                System.out.println("second largest element is: " + tempArr[j - 1]);
            }}
}
