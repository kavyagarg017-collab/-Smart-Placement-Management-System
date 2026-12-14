package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // ==========================================
    // STUDENT LOGIN
    // ==========================================

    public boolean validateStudentLogin(
            String username,
            String password
    ) {

        String sql = """
                SELECT *
                FROM users
                WHERE username = ?
                AND password = ?
                AND user_type = 'STUDENT'
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            statement.setString(2, password);

            ResultSet resultSet =
                    statement.executeQuery();

            return resultSet.next();

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ==========================================
    // PLACEMENT CELL LOGIN
    // ==========================================

    public boolean validatePlacementLogin(
            String username,
            String password
    ) {

        String sql = """
                SELECT *
                FROM users
                WHERE username = ?
                AND password = ?
                AND user_type = 'PLACEMENT_CELL'
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            statement.setString(2, password);

            ResultSet resultSet =
                    statement.executeQuery();

            return resultSet.next();

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}