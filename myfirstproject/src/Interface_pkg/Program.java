package Interface_pkg;

public class Program {
    public static void main(String[] args) {

        ArithmeticOperation addition = (int a,int b)->
        {
            return a + b;
        };

        ArithmeticOperation subtraction = (int a,int b) ->
        {
            return a - b;
        };

        System.out.println("addition is " + addition.operate(10,20));
        System.out.println("sub is " + subtraction.operate(10,5));



}

}
