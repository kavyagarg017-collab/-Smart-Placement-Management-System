package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementDriveDAO {

    // =========================================================
    // GET COMPANIES
    // =========================================================

    public List<Object[]> getCompanies() {

        List<Object[]> companies = new ArrayList<>();

        String sql = """
                SELECT company_id, company_name
                FROM companies
                WHERE status = 'ACTIVE'
                ORDER BY company_name
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()
        ) {

            while (rs.next()) {

                companies.add(
                        new Object[]{
                                rs.getInt("company_id"),
                                rs.getString("company_name")
                        }
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return companies;
    }


    // =========================================================
    // GET REQUIREMENTS FOR COMPANY
    // =========================================================

    public List<Object[]> getRequirements(
            int companyId
    ) {

        List<Object[]> requirements = new ArrayList<>();

        String sql = """
                SELECT
                    requirement_id,
                    job_role,
                    ctc,
                    vacancies
                FROM company_requirements
                WHERE company_id = ?
                ORDER BY job_role
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                requirements.add(
                        new Object[]{
                                rs.getInt("requirement_id"),
                                rs.getString("job_role"),
                                rs.getBigDecimal("ctc"),
                                rs.getInt("vacancies")
                        }
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requirements;
    }


    // =========================================================
    // GET ALL DRIVES
    // =========================================================

    public List<Object[]> getAllDrives() {

        List<Object[]> drives = new ArrayList<>();

        String sql = """
                SELECT
                    d.drive_id,
                    d.company_id,
                    d.requirement_id,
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
                    ON d.requirement_id =
                       r.requirement_id
                ORDER BY
                    d.drive_date DESC,
                    d.drive_time DESC
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()
        ) {

            while (rs.next()) {

                drives.add(
                        new Object[]{

                                rs.getInt(
                                        "drive_id"
                                ),

                                rs.getInt(
                                        "company_id"
                                ),

                                rs.getObject(
                                        "requirement_id"
                                ),

                                rs.getString(
                                        "company_name"
                                ),

                                rs.getString(
                                        "job_role"
                                ),

                                rs.getBigDecimal(
                                        "ctc"
                                ),

                                rs.getInt(
                                        "vacancies"
                                ),

                                rs.getDate(
                                        "drive_date"
                                ),

                                rs.getTime(
                                        "drive_time"
                                ),

                                rs.getString(
                                        "venue"
                                ),

                                rs.getDate(
                                        "registration_deadline"
                                ),

                                rs.getString(
                                        "status"
                                )
                        }
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return drives;
    }


    // =========================================================
    // ADD DRIVE
    // =========================================================

    public boolean addDrive(
            int companyId,
            int requirementId,
            Date driveDate,
            Time driveTime,
            String venue,
            Date registrationDeadline,
            String status
    ) {

        String sql = """
                INSERT INTO placement_drives
                (
                    company_id,
                    requirement_id,
                    drive_date,
                    drive_time,
                    venue,
                    registration_deadline,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);
            statement.setInt(2, requirementId);
            statement.setDate(3, driveDate);
            statement.setTime(4, driveTime);
            statement.setString(5, venue);
            statement.setDate(
                    6,
                    registrationDeadline
            );
            statement.setString(7, status);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================================================
    // UPDATE DRIVE
    // =========================================================

    public boolean updateDrive(
            int driveId,
            int companyId,
            int requirementId,
            Date driveDate,
            Time driveTime,
            String venue,
            Date registrationDeadline,
            String status
    ) {

        String sql = """
                UPDATE placement_drives
                SET
                    company_id = ?,
                    requirement_id = ?,
                    drive_date = ?,
                    drive_time = ?,
                    venue = ?,
                    registration_deadline = ?,
                    status = ?
                WHERE drive_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);
            statement.setInt(2, requirementId);
            statement.setDate(3, driveDate);
            statement.setTime(4, driveTime);
            statement.setString(5, venue);
            statement.setDate(
                    6,
                    registrationDeadline
            );
            statement.setString(7, status);
            statement.setInt(8, driveId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================================================
    // DELETE DRIVE
    // =========================================================

    public boolean deleteDrive(
            int driveId
    ) {

        String sql = """
                DELETE FROM placement_drives
                WHERE drive_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, driveId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}