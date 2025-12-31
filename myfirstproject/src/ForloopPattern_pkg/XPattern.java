package ForloopPattern_pkg;

public class XPattern {
    public static void main(String[] args) {
        for (int i = 1; i <=5; i++) {  //I=ROW
            for (int j = 1; j <= 5; j++) {
                if (i + j == 6 || i == j)
                    System.out.print("* ");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }}

}
