package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public boolean registerStudent(
            String name,
            String registrationNo,
            String email,
            String phone,
            String department,
            double tenthPercentage,
            double twelfthPercentage,
            double cgpa,
            int backlogs,
            String password,
            String gender) {

        String userSql = """
                INSERT INTO users
                (username, password, user_type)
                VALUES (?, ?, 'STUDENT')
                """;

        String studentSql = """
                INSERT INTO students
                (
                    user_id,
                    registration_no,
                    name,
                    email,
                    phone,
                    gender,
                    department,
                    tenth_percentage,
                    twelfth_percentage,
                    cgpa,
                    active_backlogs,
                    total_backlogs
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        Connection connection = null;

        try {

            connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            // Insert into users table
            PreparedStatement userStatement =
                    connection.prepareStatement(
                            userSql,
                            java.sql.Statement.RETURN_GENERATED_KEYS
                    );

            userStatement.setString(1, name);
            userStatement.setString(2, password);

            userStatement.executeUpdate();

            // Get generated user_id
            var keys = userStatement.getGeneratedKeys();

            if (!keys.next()) {
                connection.rollback();
                return false;
            }

            int userId = keys.getInt(1);

            // Insert into students table
            PreparedStatement studentStatement =
                    connection.prepareStatement(studentSql);

            studentStatement.setInt(1, userId);
            studentStatement.setString(2, registrationNo);
            studentStatement.setString(3, name);
            studentStatement.setString(4, email);
            studentStatement.setString(5, phone);
            studentStatement.setString(6, gender);
            studentStatement.setString(7, department);
            studentStatement.setDouble(8, tenthPercentage);
            studentStatement.setDouble(9, twelfthPercentage);
            studentStatement.setDouble(10, cgpa);
            studentStatement.setInt(11, backlogs);
            studentStatement.setInt(12, backlogs);

            studentStatement.executeUpdate();

            connection.commit();

            return true;

        } catch (Exception e) {

            try {
                if (connection != null) {
                    connection.rollback();
                }
            } catch (Exception ignored) {
            }

            e.printStackTrace();

            return false;

        } finally {

            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (Exception ignored) {
            }
        }
    }
}