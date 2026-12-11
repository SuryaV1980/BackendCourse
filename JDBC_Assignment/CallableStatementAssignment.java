package others2;

import java.sql.*;

public class CallableStatementAssignment {

    static final String URL = "jdbc:mysql://localhost:3306/school_db";
    static final String USER = "root";
    static final String PASSWORD = "password";

    // C. CALLABLE STATEMENT

    static void callableInsert(Connection con) throws SQLException {
        CallableStatement cs = con.prepareCall("{call sp_insert_student(?, ?, ?, ?)}");

        cs.setInt(1, 5);
        cs.setString(2, "Lee Ji-hoon");
        cs.setInt(3, 88);
        cs.setString(4, "Incheon");

        cs.execute();
        cs.close();
    }

    static void callableUpdate(Connection con) throws SQLException {
        CallableStatement cs = con.prepareCall("{call sp_update_mark(?, ?)}");

        cs.setInt(1, 2);
        cs.setInt(2, 92);

        cs.executeUpdate();
        cs.close();
    }

    static void callableDelete(Connection con) throws SQLException {
        CallableStatement cs = con.prepareCall("{call sp_delete_student(?)}");

        cs.setInt(1, 5);

        cs.executeUpdate();
        cs.close();
    }

    static void callableDisplay(Connection con) throws SQLException {
        CallableStatement cs = con.prepareCall("{call sp_display_student(?)}");

        cs.setInt(1, 1);

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("mark") + " " +
                    rs.getString("city"));
        }

        rs.close();
        cs.close();
    }

    static void callableGetMark(Connection con) throws SQLException {
        CallableStatement cs = con.prepareCall("{call sp_get_student_mark(?, ?)}");

        cs.setInt(1, 1);
        cs.registerOutParameter(2, Types.INTEGER);

        cs.execute();

        System.out.println("Student Mark: " + cs.getInt(2));

        cs.close();
    }

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            callableInsert(con);
            callableUpdate(con);
            callableDelete(con);
            callableDisplay(con);
            callableGetMark(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
