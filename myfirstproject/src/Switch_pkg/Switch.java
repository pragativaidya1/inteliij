package Switch_pkg;
import java.util.Scanner;

public class Switch {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number : ");
            int n = sc.nextInt();
            switch (n) {
                case 1:
                    System.out.println("samosa");
                    break;
                case 2:
                    System.out.println("burger");
                    break;
                case 3:
                    System.out.println("mangoshake");
                    break;
                default:
                    System.out.println("wake up dineshva u are dreaming bss khane ka hi dikhta");

}
    }
}
