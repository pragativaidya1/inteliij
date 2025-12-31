package Method_pkg;
import java.util.Scanner;

public class Voting {

        public int getAge() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter age: ");
            return sc.nextInt();
        }

        public void show(int age) {
            if (age >= 18) {
                System.out.println("You can vote.");
            } else {
                System.out.println("You cannot vote.");
            }
        }

        public static void main(String[] args) {
            Voting vote = new Voting();
            int age = vote.getAge();
            vote.show(age);
}
    }

