package others2;

import java.sql.*;

public class TransactionAssignment {

    static final String URL = "jdbc:mysql://localhost:3306/school_db";
    static final String USER = "root";
    static final String PASSWORD = "password";

    // D. TRANSACTIONS

    static void transactionCommit(Connection con) throws SQLException {
        con.setAutoCommit(false);

        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 6);
            ps.setString(2, "Choi Min-ho");
            ps.setInt(3, 86);
            ps.setString(4, "Seoul");
            ps.executeUpdate();

            ps.setInt(1, 7);
            ps.setString(2, "Jung Soo-bin");
            ps.setInt(3, 79);
            ps.setString(4, "Busan");
            ps.executeUpdate();

            con.commit();
            ps.close();

        } catch (SQLException e) {
            con.rollback();
            throw e;

        } finally {
            con.setAutoCommit(true);
        }
    }

    static void transactionRollback(Connection con) throws SQLException {
        con.setAutoCommit(false);

        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 8);
            ps.setString(2, "Yoon Ha-eun");
            ps.setInt(3, 50);
            ps.setString(4, "Daegu");

            ps.executeUpdate();

            con.rollback();
            ps.close();

        } finally {
            con.setAutoCommit(true);
        }
    }

    static void transactionSavepoint(Connection con) throws SQLException {
        con.setAutoCommit(false);

        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 9);
            ps.setString(2, "Han Ji-min");
            ps.setInt(3, 93);
            ps.setString(4, "Seoul");
            ps.executeUpdate();

            Savepoint sp = con.setSavepoint();

            ps.setInt(1, 10);
            ps.setString(2, "Kang Tae-hyun");
            ps.setInt(3, 68);
            ps.setString(4, "Busan");
            ps.executeUpdate();

            ps.setInt(1, 11);
            ps.setString(2, "Shin Ye-eun");
            ps.setInt(3, 74);
            ps.setString(4, "Incheon");
            ps.executeUpdate();

            con.rollback(sp);
            con.commit();

            ps.close();

        } catch (SQLException e) {
            con.rollback();
            throw e;

        } finally {
            con.setAutoCommit(true);
        }
    }

    static void transactionBatch(Connection con) throws SQLException {
        con.setAutoCommit(false);

        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 12);
            ps.setString(2, "Kim Soo-hyun");
            ps.setInt(3, 82);
            ps.setString(4, "Seoul");
            ps.addBatch();

            ps.setInt(1, 13);
            ps.setString(2, "Park Eun-bin");
            ps.setInt(3, 90);
            ps.setString(4, "Busan");
            ps.addBatch();

            ps.setInt(1, 14);
            ps.setString(2, "Lee Do-hyun");
            ps.setInt(3, 96);
            ps.setString(4, "Incheon");
            ps.addBatch();

            ps.setInt(1, 15);
            ps.setString(2, "Bae Suzy");
            ps.setInt(3, 77);
            ps.setString(4, "Daegu");
            ps.addBatch();

            ps.setInt(1, 16);
            ps.setString(2, "Song Kang");
            ps.setInt(3, 85);
            ps.setString(4, "Seoul");
            ps.addBatch();

            ps.executeBatch();
            con.commit();

            ps.close();

        } catch (SQLException e) {
            con.rollback();
            throw e;

        } finally {
            con.setAutoCommit(true);
        }
    }

    static void transactionCount(Connection con) throws SQLException {
        Statement stmt = con.createStatement();

        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM student");

        if (rs.next()) {
            System.out.println("Total Students: " + rs.getInt("total"));
        }

        rs.close();
        stmt.close();
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            transactionCommit(con);
            transactionRollback(con);
            transactionSavepoint(con);
            transactionBatch(con);
            transactionCount(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
