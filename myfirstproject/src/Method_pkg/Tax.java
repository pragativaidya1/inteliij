package Method_pkg;
import java.util.Scanner;

public class Tax {
    public float getTax(float sal) {
            if (sal <= 150000) {
                return 0;
            } else if (sal <= 300000) {
                return sal * 0.10f;
            } else if (sal <= 500000) {
                return sal * 0.20f;
            } else {
                return sal * 0.30f;
            }
        }

        public static void main(String[] args) {
            Tax tx = new Tax();
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter salary: ");
            float sal = sc.nextFloat();
            float taxAmount = tx.getTax(sal);
            System.out.println("Tax amount: " + taxAmount);
        }
    }

