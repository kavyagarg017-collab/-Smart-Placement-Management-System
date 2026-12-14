package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CertificatesDAO {

    // ================= GET CERTIFICATES =================

    public List<Object[]> getCertificates(String username) {

        List<Object[]> certificates = new ArrayList<>();

        String sql = """
                SELECT
                    c.certificate_id,
                    c.certificate_name,
                    c.platform,
                    c.issuer,
                    c.issue_date,
                    c.credential_id,
                    c.certificate_url
                FROM certificates c
                JOIN students s
                    ON c.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                ORDER BY c.issue_date DESC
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

                certificates.add(new Object[]{
                        resultSet.getInt("certificate_id"),
                        resultSet.getString("certificate_name"),
                        resultSet.getString("platform"),
                        resultSet.getString("issuer"),
                        resultSet.getDate("issue_date"),
                        resultSet.getString("credential_id"),
                        resultSet.getString("certificate_url")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return certificates;
    }


    // ================= ADD CERTIFICATE =================

    public boolean addCertificate(
            String username,
            String certificateName,
            String platform,
            String issuer,
            String issueDate,
            String credentialId,
            String certificateUrl) {

        String findStudentSql = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String insertSql = """
                INSERT INTO certificates
                (
                    student_id,
                    certificate_name,
                    platform,
                    issuer,
                    issue_date,
                    credential_id,
                    certificate_url
                )
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement findStatement =
                        connection.prepareStatement(
                                findStudentSql
                        )
        ) {

            findStatement.setString(1, username);

            ResultSet studentResult =
                    findStatement.executeQuery();

            if (!studentResult.next()) {
                return false;
            }

            int studentId =
                    studentResult.getInt("student_id");

            try (
                    PreparedStatement statement =
                            connection.prepareStatement(
                                    insertSql
                            )
            ) {

                statement.setInt(1, studentId);
                statement.setString(2, certificateName);
                statement.setString(3, platform);
                statement.setString(4, issuer);

                if (issueDate.isEmpty()) {
                    statement.setNull(
                            5,
                            java.sql.Types.DATE
                    );
                } else {
                    statement.setDate(
                            5,
                            java.sql.Date.valueOf(issueDate)
                    );
                }

                statement.setString(6, credentialId);
                statement.setString(7, certificateUrl);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= UPDATE CERTIFICATE =================

    public boolean updateCertificate(
            int certificateId,
            String certificateName,
            String platform,
            String issuer,
            String issueDate,
            String credentialId,
            String certificateUrl) {

        String sql = """
                UPDATE certificates
                SET
                    certificate_name = ?,
                    platform = ?,
                    issuer = ?,
                    issue_date = ?,
                    credential_id = ?,
                    certificate_url = ?
                WHERE certificate_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, certificateName);
            statement.setString(2, platform);
            statement.setString(3, issuer);

            if (issueDate.isEmpty()) {
                statement.setNull(
                        4,
                        java.sql.Types.DATE
                );
            } else {
                statement.setDate(
                        4,
                        java.sql.Date.valueOf(issueDate)
                );
            }

            statement.setString(5, credentialId);
            statement.setString(6, certificateUrl);
            statement.setInt(7, certificateId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= DELETE CERTIFICATE =================

    public boolean deleteCertificate(
            int certificateId) {

        String sql = """
                DELETE FROM certificates
                WHERE certificate_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, certificateId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}