import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeemanagementsystem", "root", "");
            s= c.createStatement();
            System.out.println("Connected to the database successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
       // new Conn();
    }
}
