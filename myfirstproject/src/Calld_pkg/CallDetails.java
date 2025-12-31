package Calld_pkg;
import java.util.Scanner;

public class CallDetails {
    private String calldetails;
    String calld[];

    public void setCalldetails(String calldetails)
    {
        this.calldetails=calldetails;
        calld=this.calldetails.split(":");

    }
    public int getId()
    {
        return Integer.parseInt(calld[0]);
    }
    public long getNumber() {
        return Long.parseLong(calld[1]);
    }
    public float getDuration(){
        return Float.parseFloat(calld[2]);
    }

}
