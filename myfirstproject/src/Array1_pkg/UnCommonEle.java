package Array1_pkg;
import java.util.Scanner;

public class UnCommonEle {

        public void getUncommon(int arr1[], int arr2[]) {
            for (int i = 0; i < arr1.length; i++) {

                boolean found = false;
                for (int j = 0; j < arr2.length; j++) {
                    if (arr1[i] == arr2[j]) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.print(arr1[i] + " ");
                }
            }

            for (int i = 0; i < arr2.length; i++) {

                boolean found = false;
                for (int j = 0; j < arr1.length; j++) {
                    if (arr2[i] == arr1[j]) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.print(arr2[i] + " ");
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

            UnCommonEle ue = new UnCommonEle();
            System.out.println("Uncommon elements are : ");
            ue.getUncommon(arr1, arr2);


        }
    }

