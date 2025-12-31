package ForloopPattern_pkg;

public class ReversePyramid {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {  //I=ROW
            for (int j = 1; j <= 5; j++) {
                if (j >= i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();

        }
    }

}
