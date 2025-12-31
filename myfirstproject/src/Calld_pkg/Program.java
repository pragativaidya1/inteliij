package Calld_pkg;
import java.util.Scanner;

public class Program {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the call details:");

        String calldetails=sc.next();

        CallDetails cd=new CallDetails();
        cd.setCalldetails(calldetails);

        System.out.println("id is: " +cd.getId());
        System.out.println("number is: "+cd.getNumber());
        System.out.println("duration is: "+cd.getDuration());


        }
    }


