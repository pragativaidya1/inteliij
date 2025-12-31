package Recursion_pkg;
import java.util.*;

public class TowerOfHanoi {
    public static void towerOfHanoi(int n,String src,String helper,String dest){
        if (n==1){
            System.out.println("transfer disk " + n + " from " + src +" + to " + dest );
            return;
        }
        towerOfHanoi(n-1,src,dest,helper);
        System.out.println("transfer disk " + n + " from " + src +" + to " + dest );
        towerOfHanoi(n-1,helper,src,dest);
    }
     public static void main(String []args){
        //int n=1;
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the disk number:");
         int n= sc.nextInt();
         towerOfHanoi(n,"s","h","d");
     }
}

