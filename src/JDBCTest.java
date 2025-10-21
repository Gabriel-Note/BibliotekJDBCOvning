
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class JDBCTest {
    static Statement dbConnection(String dbName, String password) throws SQLException {
        // throw exeption behövs för att getConnection ska bli glad, try catch med samma funkar också om inte bättre.
        // Skapa anslutningsinformation
        String url = "jdbc:mysql://localhost:3306/" + dbName;
        String user = "root";
        //String password = "12345";  // ÄNDRA!

        Connection conn = DriverManager.getConnection(url, user, password);

        Statement stmt = conn.createStatement();

        return stmt;
    }
}
