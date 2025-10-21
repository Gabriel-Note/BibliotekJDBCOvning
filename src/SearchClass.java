import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchClass {
    public void seeAllBooks() throws SQLException {
        String sql = "SELECT * FROM books";

        ResultSet rs = JDBCTest.dbConnection("nilsbibliotekövning", "12345").executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("book_id");
            String title = rs.getString("title");

            System.out.println(id + ": " + title);
        }
        // Försök ansluta
        // TODO: Använd DriverManager.getConnection()
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Hantera SQLException om det misslyckas
    }

    public void seeAllLoans() throws SQLException { // try making this into a try with resources statement
        String sql = "SELECT * FROM loans";

        ResultSet rs = JDBCTest.dbConnection("nilsbibliotekövning", "12345").executeQuery(sql);

        System.out.printf("%-15s %-10s %-10s\n", "loan_id", "book_id", "member_id");

        while (rs.next()) {
            int id = rs.getInt("loan_id");
            int bookId = rs.getInt("book_id");
            int memberId = rs.getInt("member_id");

            System.out.printf("%-15s %-10s %-10s\n", id, bookId, memberId);
        }
        // Försök ansluta
        // TODO: Använd DriverManager.getConnection()
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Hantera SQLException om det misslyckas
    }

    public void seeSomeLoans() throws SQLException{
        String sql =
                "select b.title as Title, m.name as Name, m.member_id as MemberID, loan_date as LoanDate, return_date as ReturnDate\n" +
                "from loans\n" +
                "join books b on loans.book_id = b.book_id\n" +
                "join members m on loans.member_id = m.member_id;";

        ResultSet rs = JDBCTest.dbConnection("nilsbibliotekövning", "12345").executeQuery(sql);


        final int COL1 = 40, COL2 = 30, COL3 = 10, COL4 = 15, COL5 = 15;

        System.out.printf(
                "%-" + COL1 + "s " +
                "%-" + COL2 + "s " +
                "%-" + COL3 + "s " +
                "%-" + COL4 + "s " +
                "%-" + COL5 + "s\n",
                "Title", "Name", "MemberID", "LoanDate", "ReturnDate");

        while (rs.next()) {
            String title = rs.getString("title");
//            System.out.println("titeln");
            String name = rs.getString("name");
//            System.out.println("namn");
            int memberId = rs.getInt("MemberID");
//            System.out.println("medlem");
            String loanDate = rs.getString("LoanDate");
//            System.out.println("lån");
            String returnDate = rs.getString("ReturnDate");
//            System.out.println("retur");

            System.out.printf(
                    "%-" + COL1 + "s " +
                    "%-" + COL2 + "s " +
                    "%-" + COL3 + "s " +
                    "%-" + COL4 + "s " +
                    "%-" + COL5 + "s\n",
                    title, name, memberId, loanDate, returnDate);
        }
        // Försök ansluta
        // TODO: Använd DriverManager.getConnection()
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Skriv ut ett meddelande om det lyckas
        // TODO: Hantera SQLException om det misslyckas
    }
}
