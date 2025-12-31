package Recursion_pkg;
import java.util.*;

public class Sum {
    public static void printSum(int i,int n,int sum){
        if (i==n){
            sum +=i;
            System.out.println(sum);
            return;

        }
        sum +=i;
        printSum(i+1,n,sum);
        System.out.println(i);

        } public static void main (String [] args){
        System.out.println("the sum of first natural numbers are:");
       printSum(1,9,0);

    }

}
