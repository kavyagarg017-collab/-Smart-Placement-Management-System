package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentApplicationsDAO {

    public List<Object[]> getAvailableDrives() {

        List<Object[]> drives = new ArrayList<>();

        String sql = """
                SELECT
                    d.drive_id,
                    c.company_id,
                    c.company_name,
                    r.job_role,
                    r.ctc,
                    r.vacancies,
                    d.drive_date,
                    d.drive_time,
                    d.venue,
                    d.registration_deadline,
                    d.status
                FROM placement_drives d
                JOIN companies c
                    ON d.company_id = c.company_id
                LEFT JOIN company_requirements r
                    ON d.requirement_id = r.requirement_id
                WHERE c.status = 'ACTIVE'
                AND d.status IN ('UPCOMING', 'ONGOING')
                ORDER BY d.drive_date, d.drive_time
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                drives.add(new Object[]{

                        resultSet.getInt("drive_id"),
                        resultSet.getInt("company_id"),
                        resultSet.getString("company_name"),
                        resultSet.getString("job_role"),
                        resultSet.getBigDecimal("ctc"),
                        resultSet.getInt("vacancies"),
                        resultSet.getDate("drive_date"),
                        resultSet.getTime("drive_time"),
                        resultSet.getString("venue"),
                        resultSet.getDate(
                                "registration_deadline"
                        ),
                        resultSet.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return drives;
    }


    public boolean hasApplied(
            String username,
            int companyId,
            int driveId
    ) {

        String sql = """
                SELECT a.application_id
                FROM applications a
                JOIN students s
                    ON a.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                AND a.company_id = ?
                AND a.drive_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);
            statement.setInt(2, companyId);
            statement.setInt(3, driveId);

            ResultSet resultSet =
                    statement.executeQuery();

            return resultSet.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    public boolean applyForDrive(
            String username,
            int companyId,
            int driveId
    ) {

        String findStudentSQL = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String insertSQL = """
                INSERT INTO applications
                (student_id, company_id, drive_id, status)
                VALUES (?, ?, ?, 'APPLIED')
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();
                PreparedStatement findStudent =
                        connection.prepareStatement(
                                findStudentSQL
                        )
        ) {

            findStudent.setString(
                    1,
                    username
            );

            ResultSet resultSet =
                    findStudent.executeQuery();

            if (!resultSet.next()) {
                return false;
            }

            int studentId =
                    resultSet.getInt("student_id");


            try (
                    PreparedStatement insert =
                            connection.prepareStatement(
                                    insertSQL
                            )
            ) {

                insert.setInt(
                        1,
                        studentId
                );

                insert.setInt(
                        2,
                        companyId
                );

                insert.setInt(
                        3,
                        driveId
                );

                return insert.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    public List<Object[]> getMyApplications(
            String username
    ) {

        List<Object[]> applications =
                new ArrayList<>();

        String sql = """
                SELECT
                    a.application_id,
                    c.company_name,
                    r.job_role,
                    r.ctc,
                    d.drive_date,
                    d.venue,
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

            statement.setString(
                    1,
                    username
            );

            ResultSet resultSet =
                    statement.executeQuery();

            while (resultSet.next()) {

                applications.add(new Object[]{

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

                        resultSet.getString(
                                "venue"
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

        return applications;
    }
}