package Opps_pkg;
import java.util.Scanner;
public class Rectangle {
    private double length;
    private double breadth;

  public void read(){
      Scanner sc=new Scanner(System.in);
      System.out.println("enter length and breadth of Rectangle:");
      length= sc.nextDouble();
      breadth= sc.nextDouble();

  }
  public void area(){
      System.out.println("area of rectangle is :" + length*breadth);
  }

  public  void perimeter(){
      System.out.println("the perimeter of rectangle is:" + 2*(length+breadth));

  }
  }
