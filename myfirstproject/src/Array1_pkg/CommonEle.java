package Array1_pkg;
import java.util.*;

public class CommonEle {

        public void findCommanEle(int arr1[], int arr2[]) {
            for (int i = 0; i < arr1.length; i++) {
                for (int j = 0; j < arr2.length; j++) {
                    if (arr1[i] == arr2[j]) {
                        System.out.print(arr1[i] + " ");
                    }
                }
            }
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of the first array: ");
            int size1 = sc.nextInt();
            int[] arr1 = new int[size1];
            System.out.println("Enter the elements of the first array: ");
            for (int i = 0; i < size1; i++) {
                arr1[i] = sc.nextInt();
            }

            System.out.println("Enter the size of the second array: ");
            int size2 = sc.nextInt();
            int[] arr2 = new int[size2];
            System.out.println("Enter the elements of the second array: ");
            for (int i = 0; i < size2; i++) {
                arr2[i] = sc.nextInt();
            }

            CommonEle ce = new CommonEle();
            System.out.println("Common elements are : ");
            ce.findCommanEle(arr1,arr2);

    }
}
