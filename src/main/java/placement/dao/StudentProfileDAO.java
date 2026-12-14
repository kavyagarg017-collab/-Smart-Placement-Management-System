package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentProfileDAO {

    // ---------------- GET STUDENT PROFILE ----------------

    public ResultSet getStudentProfile(String username)
            throws Exception {

        String sql = """
                SELECT
                    s.student_id,
                    s.registration_no,
                    s.name,
                    s.email,
                    s.phone,
                    s.gender,
                    s.department,
                    s.section,
                    s.batch_year,
                    s.tenth_percentage,
                    s.twelfth_percentage,
                    s.cgpa,
                    s.active_backlogs,
                    s.total_backlogs
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, username);

        return statement.executeQuery();
    }


    // ---------------- UPDATE STUDENT PROFILE ----------------

    public boolean updateStudentProfile(
            String username,
            String email,
            String phone,
            String gender,
            String department,
            String section,
            int batchYear,
            double tenthPercentage,
            double twelfthPercentage,
            double cgpa,
            int activeBacklogs,
            int totalBacklogs) {

        String sql = """
                UPDATE students s
                JOIN users u
                    ON s.user_id = u.user_id
                SET
                    s.email = ?,
                    s.phone = ?,
                    s.gender = ?,
                    s.department = ?,
                    s.section = ?,
                    s.batch_year = ?,
                    s.tenth_percentage = ?,
                    s.twelfth_percentage = ?,
                    s.cgpa = ?,
                    s.active_backlogs = ?,
                    s.total_backlogs = ?
                WHERE u.username = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);
            statement.setString(2, phone);
            statement.setString(3, gender);
            statement.setString(4, department);
            statement.setString(5, section);
            statement.setInt(6, batchYear);
            statement.setDouble(7, tenthPercentage);
            statement.setDouble(8, twelfthPercentage);
            statement.setDouble(9, cgpa);
            statement.setInt(10, activeBacklogs);
            statement.setInt(11, totalBacklogs);
            statement.setString(12, username);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}