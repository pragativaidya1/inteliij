class Pen {
    String type;
    String color;


public void write() {
    System.out.println("write something||| i am pragati vaidya");
}
public void printColor(){
    System.out.println( this.color);
}
}
public class OOps{

    public static void main(String[]args){

    Pen pen1=new Pen();
    pen1.type= "gel";
    pen1.color="red";

        Pen pen2=new Pen();
        pen2.color="Blue";
    pen1.write();
    pen2.printColor();
    }}
