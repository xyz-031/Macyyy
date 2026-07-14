package fitnessapp;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DBConnection {
    public static Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitnessappdb", "root", ""); // Change "root" and "" to your DB credentials
            return conn;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed: " + e);
            return null;
        }
    }
}
