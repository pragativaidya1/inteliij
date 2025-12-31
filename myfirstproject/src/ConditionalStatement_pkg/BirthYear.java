package ConditionalStatement_pkg;
import java.util.Scanner;
public class BirthYear {
    public static void main(String[] args) {

        int year, age;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter birth year:  ");
        year = scanner.nextInt();
        age = 2025 - year;

        if (age <= 0)
            System.out.println("invalid birth year entered ");
        else if (age <= 7)
            System.out.println("child with age " + age);
        else if (age <= 18)
            System.out.println("teenage with age " + age);
        else if (age <= 80)
            System.out.println("adult with age " + age);
        else
            System.out.println("u might be dead ");


    }
    }
