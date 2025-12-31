package Method_pkg;
import java.util.Scanner;

import java.util.Scanner;

public class FullName {

        public static String getFullName(String fname, String mname, String lname) {
            return fname + " " + mname + " " + lname;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter first name: ");
            String fname = scanner.next();
            System.out.print("Enter middle name: ");
            String mname = scanner.next();
            System.out.print("Enter last name: ");
            String lname = scanner.next();

            System.out.println( "Your full name is: "  + getFullName(fname, mname,lname));
        }
    }

