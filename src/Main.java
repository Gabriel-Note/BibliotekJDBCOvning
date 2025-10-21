import java.sql.*;
public class Main {
    public static void main(String[] args) throws SQLException {

        JDBCTest jdbc = new JDBCTest();

        SearchClass sc = new SearchClass();
        sc.seeAllBooks();
        System.out.println("---------------------------");
        sc.seeAllLoans();
        System.out.println("---------------------------");
        sc.seeSomeLoans();

    }
}