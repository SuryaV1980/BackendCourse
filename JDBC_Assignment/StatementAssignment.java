package others2;

import java.sql.*;

public class StatementAssignment {

    static final String URL = "jdbc:mysql://localhost:3306/school_db";
    static final String USER = "root";
    static final String PASSWORD = "password";

    // A. STATEMENT

    static void statementInsert(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("INSERT INTO student VALUES (4, 'Kim Min-jun', 91, 'Seoul')");
        stmt.close();
    }

    static void statementDisplayAll(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM student");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("mark") + " " +
                    rs.getString("city"));
        }

        rs.close();
        stmt.close();
    }

    static void statementUpdateMark(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("UPDATE student SET mark = 95 WHERE name = 'Kim Min-jun'");
        stmt.close();
    }

    static void statementDelete(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("DELETE FROM student WHERE id = 3");
        stmt.close();
    }

    static void statementDisplayAbove80(Connection con) throws SQLException {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM student WHERE mark > 80");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("mark"));
        }

        rs.close();
        stmt.close();
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            statementInsert(con);
            statementDisplayAll(con);
            statementUpdateMark(con);
            statementDelete(con);
            statementDisplayAbove80(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
