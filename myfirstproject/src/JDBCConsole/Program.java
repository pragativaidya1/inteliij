package JDBCConsole;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Program
{
    public static void main(String[] args) {
        try {
            //step 1: load the driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Step 2 : connection Establish
            Connection con = DriverManager.getConnection
                    ("jdbc:mysql://localhost:3306/empdb?useTimezone=true&serverTimezone=UTC",
                            "root", "sa123");

            //Step 3: create Statment Obj
            PreparedStatement preparedStatement = con.prepareStatement("select * from emp");
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next() == true) {
                System.out.println("Id is " + rs.getString(1));
                System.out.println("Name is " + rs.getString(2));
                System.out.println("sal is " + rs.getString(3));
                System.out.println("Des is " + rs.getString(4));
                System.out.println("Exp is " + rs.getString(5));
                System.out.println("\n\n\n");
            }

            con.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
