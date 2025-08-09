package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {

    public static Connection connect() {
        Connection conn = null;
        try {
            // Example: adjust DB name, username and password as needed
            String url = "jdbc:mysql://localhost:3306/data"; 
            String user = "root";  
            String password = "";  
            conn = DriverManager.getConnection(url, user, password);
            System.out.println(" Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println(" Database Connection Failed!");
            e.printStackTrace();
        }

        return conn;
    }
}
