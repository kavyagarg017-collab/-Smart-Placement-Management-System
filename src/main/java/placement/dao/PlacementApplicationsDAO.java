package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementApplicationsDAO {

    // =========================================================
    // GET ALL APPLICATIONS
    // =========================================================

    public List<Object[]> getApplications(
            String search,
            String status
    ) {

        List<Object[]> applications =
                new ArrayList<>();

        StringBuilder sql =
                new StringBuilder("""
                SELECT
                    a.application_id,
                    s.student_id,
                    s.registration_no,
                    s.name AS student_name,
                    s.department,
                    s.batch_year,
                    c.company_id,
                    c.company_name,
                    r.job_role,
                    r.ctc,
                    d.drive_id,
                    d.drive_date,
                    d.drive_time,
                    d.venue,
                    a.application_date,
                    a.status
                FROM applications a

                JOIN students s
                    ON a.student_id = s.student_id

                JOIN companies c
                    ON a.company_id = c.company_id

                LEFT JOIN company_requirements r
                    ON a.drive_id IS NULL
                    OR r.requirement_id =
                       (
                           SELECT pd.requirement_id
                           FROM placement_drives pd
                           WHERE pd.drive_id = a.drive_id
                       )

                LEFT JOIN placement_drives d
                    ON a.drive_id = d.drive_id

                WHERE 1 = 1
                """);


        List<String> parameters =
                new ArrayList<>();


        // -----------------------------------------------------
        // SEARCH
        // -----------------------------------------------------

        if (
                search != null
                        &&
                        !search.trim().isEmpty()
        ) {

            sql.append("""
                    AND (
                        LOWER(s.name) LIKE ?
                        OR LOWER(s.registration_no) LIKE ?
                        OR LOWER(c.company_name) LIKE ?
                        OR LOWER(r.job_role) LIKE ?
                        OR LOWER(a.status) LIKE ?
                    )
                    """);


            String value =
                    "%"
                            + search.trim().toLowerCase()
                            + "%";


            parameters.add(value);
            parameters.add(value);
            parameters.add(value);
            parameters.add(value);
            parameters.add(value);
        }


        // -----------------------------------------------------
        // STATUS FILTER
        // -----------------------------------------------------

        if (
                status != null
                        &&
                        !status.equals("ALL")
        ) {

            sql.append(
                    " AND a.status = ? "
            );

            parameters.add(status);
        }


        sql.append("""
                ORDER BY a.application_id DESC
                """);


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
                                sql.toString()
                        )
        ) {

            for (
                    int i = 0;
                    i < parameters.size();
                    i++
            ) {

                statement.setString(
                        i + 1,
                        parameters.get(i)
                );
            }


            ResultSet rs =
                    statement.executeQuery();


            while (rs.next()) {

                applications.add(
                        new Object[]{

                                rs.getInt(
                                        "application_id"
                                ),

                                rs.getInt(
                                        "student_id"
                                ),

                                rs.getString(
                                        "registration_no"
                                ),

                                rs.getString(
                                        "student_name"
                                ),

                                rs.getString(
                                        "department"
                                ),

                                rs.getInt(
                                        "batch_year"
                                ),

                                rs.getInt(
                                        "company_id"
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

                                rs.getObject(
                                        "drive_id"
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
                                        "application_date"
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


        return applications;
    }


    // =========================================================
    // GET SINGLE APPLICATION
    // =========================================================

    public Object[] getApplication(
            int applicationId
    ) {

        String sql = """
                SELECT
                    a.application_id,

                    s.student_id,
                    s.registration_no,
                    s.name AS student_name,
                    s.email,
                    s.phone,
                    s.department,
                    s.section,
                    s.batch_year,
                    s.tenth_percentage,
                    s.twelfth_percentage,
                    s.cgpa,
                    s.active_backlogs,
                    s.total_backlogs,

                    c.company_id,
                    c.company_name,
                    c.industry,
                    c.website,
                    c.hr_name,
                    c.hr_email,
                    c.hr_phone,
                    c.location,

                    r.job_role,
                    r.job_description,
                    r.ctc,
                    r.vacancies,

                    d.drive_id,
                    d.drive_date,
                    d.drive_time,
                    d.venue,
                    d.registration_deadline,

                    a.application_date,
                    a.status

                FROM applications a

                JOIN students s
                    ON a.student_id = s.student_id

                JOIN companies c
                    ON a.company_id = c.company_id

                LEFT JOIN placement_drives d
                    ON a.drive_id = d.drive_id

                LEFT JOIN company_requirements r
                    ON d.requirement_id =
                       r.requirement_id

                WHERE a.application_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    applicationId
            );


            ResultSet rs =
                    statement.executeQuery();


            if (rs.next()) {

                return new Object[]{

                        rs.getInt(
                                "application_id"
                        ),

                        rs.getInt(
                                "student_id"
                        ),

                        rs.getString(
                                "registration_no"
                        ),

                        rs.getString(
                                "student_name"
                        ),

                        rs.getString(
                                "email"
                        ),

                        rs.getString(
                                "phone"
                        ),

                        rs.getString(
                                "department"
                        ),

                        rs.getString(
                                "section"
                        ),

                        rs.getInt(
                                "batch_year"
                        ),

                        rs.getBigDecimal(
                                "tenth_percentage"
                        ),

                        rs.getBigDecimal(
                                "twelfth_percentage"
                        ),

                        rs.getBigDecimal(
                                "cgpa"
                        ),

                        rs.getInt(
                                "active_backlogs"
                        ),

                        rs.getInt(
                                "total_backlogs"
                        ),

                        rs.getInt(
                                "company_id"
                        ),

                        rs.getString(
                                "company_name"
                        ),

                        rs.getString(
                                "industry"
                        ),

                        rs.getString(
                                "website"
                        ),

                        rs.getString(
                                "hr_name"
                        ),

                        rs.getString(
                                "hr_email"
                        ),

                        rs.getString(
                                "hr_phone"
                        ),

                        rs.getString(
                                "location"
                        ),

                        rs.getString(
                                "job_role"
                        ),

                        rs.getString(
                                "job_description"
                        ),

                        rs.getBigDecimal(
                                "ctc"
                        ),

                        rs.getInt(
                                "vacancies"
                        ),

                        rs.getObject(
                                "drive_id"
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

                        rs.getDate(
                                "application_date"
                        ),

                        rs.getString(
                                "status"
                        )
                };
            }

        } catch (Exception e) {

            e.printStackTrace();
        }


        return null;
    }


    // =========================================================
    // UPDATE APPLICATION STATUS
    // =========================================================

    public boolean updateStatus(
            int applicationId,
            String status
    ) {

        String sql = """
                UPDATE applications
                SET status = ?
                WHERE application_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(
                    1,
                    status
            );

            statement.setInt(
                    2,
                    applicationId
            );


            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }


        return false;
    }
}