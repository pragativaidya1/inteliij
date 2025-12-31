package Recursion_pkg;

import java.util.Scanner;

public class Permutation {
    public static void printPerm(String str,String permutation){
        if (str.length()==0){
            System.out.println(permutation);
            return;
        }
        for (int i=0;i<str.length();i++){
            char Curchar=str.charAt(i);
            String newstr=str.substring(0,i)+ str.substring(i+1);
            printPerm(newstr,permutation + Curchar);
        }
    }
    public static void main(String[]args){
       // String str="abc";
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any string:");
       String str= sc.nextLine();
        printPerm(str,"");
    }
}
