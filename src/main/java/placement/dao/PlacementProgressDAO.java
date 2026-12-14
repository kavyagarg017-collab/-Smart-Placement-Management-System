package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlacementProgressDAO {

    public List<Object[]> getStudentProgress(String username) {

        List<Object[]> progress = new ArrayList<>();

        String sql = """
                SELECT
                    a.application_id,
                    c.company_name,
                    r.job_role,
                    r.ctc,
                    d.drive_date,
                    a.application_date,
                    a.status
                FROM applications a
                JOIN students s
                    ON a.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                JOIN companies c
                    ON a.company_id = c.company_id
                LEFT JOIN placement_drives d
                    ON a.drive_id = d.drive_id
                LEFT JOIN company_requirements r
                    ON d.requirement_id = r.requirement_id
                WHERE u.username = ?
                ORDER BY a.application_id DESC
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            ResultSet resultSet =
                    statement.executeQuery();

            while (resultSet.next()) {

                progress.add(new Object[]{

                        resultSet.getInt(
                                "application_id"
                        ),

                        resultSet.getString(
                                "company_name"
                        ),

                        resultSet.getString(
                                "job_role"
                        ),

                        resultSet.getBigDecimal(
                                "ctc"
                        ),

                        resultSet.getDate(
                                "drive_date"
                        ),

                        resultSet.getDate(
                                "application_date"
                        ),

                        resultSet.getString(
                                "status"
                        )
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return progress;
    }
}