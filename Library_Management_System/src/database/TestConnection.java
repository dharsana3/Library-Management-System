package database;
import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/library_management";
        String user = "root"; 
        String password = "AD_0226";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connection successful!");
            con.close();
        } catch (Exception e) {
            System.out.println("❌ Connection failed!");
            e.printStackTrace();
        }
    }
}
