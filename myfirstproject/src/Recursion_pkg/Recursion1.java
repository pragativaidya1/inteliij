package Recursion_pkg;

import java.util.Scanner;

public class Recursion1 {

    public static void printNumb ( int n){
        if (n == 0)
            return;
        System.out.println(n);
      // printNumb(n - 1);
        //2nd case
       // printNumb(n+1);

    }
  public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
      System.out.println("enter the number:");
      int n= sc.nextInt();
     // int n = 5;
      printNumb( n);

  }

  }

