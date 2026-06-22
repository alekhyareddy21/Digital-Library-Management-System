import java.sql.*;

public class DatabaseConnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/librarydb",
            "root",
            "password"
        );
    }
}
