package others2;

import java.sql.*;

public class PreparedStatementAssignment {

    static final String URL = "jdbc:mysql://localhost:3306/school_db";
    static final String USER = "root";
    static final String PASSWORD = "password";

    // B. PREPARED STATEMENT

    static void preparedInsert(Connection con) throws SQLException {
        String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 17);
        ps.setString(2, "Park Seo-jun");
        ps.setInt(3, 88);
        ps.setString(4, "Busan");

        ps.executeUpdate();
        ps.close();
    }

    static void preparedUpdate(Connection con) throws SQLException {
        String sql = "UPDATE student SET mark = ? WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 92);
        ps.setInt(2, 2);

        ps.executeUpdate();
        ps.close();
    }

    static void preparedDisplayById(Connection con) throws SQLException {
        String sql = "SELECT * FROM student WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 1);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("mark") + " " +
                    rs.getString("city"));
        }

        rs.close();
        ps.close();
    }

    static void preparedDisplayByCity(Connection con) throws SQLException {
        String sql = "SELECT * FROM student WHERE city = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "Seoul");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("mark"));
        }

        rs.close();
        ps.close();
    }

    static void preparedDelete(Connection con) throws SQLException {
        String sql = "DELETE FROM student WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 17);

        ps.executeUpdate();
        ps.close();
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            preparedInsert(con);
            preparedUpdate(con);
            preparedDisplayById(con);
            preparedDisplayByCity(con);
            preparedDelete(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
