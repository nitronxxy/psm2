import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
     
    private static final String URL = "jdbc:mysql://localhost:3306/psm2";
    private static final String USER = "javauser";
    private static final String PASSWORD = "javauser";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
