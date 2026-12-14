package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementStatisticsDAO {

    // =========================================================
    // OVERALL STATISTICS
    // =========================================================

    public Object[] getOverallStatistics() {

        String sql = """
                SELECT

                    (SELECT COUNT(*)
                     FROM students) AS total_students,

                    (SELECT COUNT(DISTINCT student_id)
                     FROM applications
                     WHERE status = 'SELECTED')
                     AS students_placed,

                    (SELECT COUNT(*)
                     FROM companies
                     WHERE status = 'ACTIVE')
                     AS total_companies,

                    (SELECT COUNT(*)
                     FROM placement_drives
                     WHERE status <> 'CANCELLED')
                     AS total_drives,

                    (SELECT COUNT(*)
                     FROM applications)
                     AS total_applications,

                    (SELECT COALESCE(
                        MAX(r.ctc), 0
                    )
                     FROM applications a
                     JOIN placement_drives d
                       ON a.drive_id = d.drive_id
                     JOIN company_requirements r
                       ON d.requirement_id =
                          r.requirement_id
                     WHERE a.status = 'SELECTED')
                     AS highest_package,

                    (SELECT COALESCE(
                        AVG(r.ctc), 0
                    )
                     FROM applications a
                     JOIN placement_drives d
                       ON a.drive_id = d.drive_id
                     JOIN company_requirements r
                       ON d.requirement_id =
                          r.requirement_id
                     WHERE a.status = 'SELECTED')
                     AS average_package
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        statement.executeQuery()
        ) {

            if (rs.next()) {

                return new Object[]{

                        rs.getInt(
                                "total_students"
                        ),

                        rs.getInt(
                                "students_placed"
                        ),

                        rs.getInt(
                                "total_companies"
                        ),

                        rs.getInt(
                                "total_drives"
                        ),

                        rs.getInt(
                                "total_applications"
                        ),

                        rs.getBigDecimal(
                                "highest_package"
                        ),

                        rs.getBigDecimal(
                                "average_package"
                        )
                };
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return new Object[]{
                0,
                0,
                0,
                0,
                0,
                0,
                0
        };
    }


    // =========================================================
    // DEPARTMENT STATISTICS
    // =========================================================

    public List<Object[]> getDepartmentStatistics() {

        List<Object[]> result =
                new ArrayList<>();

        String sql = """
                SELECT
                    s.department,

                    COUNT(DISTINCT s.student_id)
                        AS total_students,

                    COUNT(
                        DISTINCT
                        CASE
                            WHEN a.status = 'SELECTED'
                            THEN s.student_id
                        END
                    ) AS placed_students

                FROM students s

                LEFT JOIN applications a
                    ON s.student_id = a.student_id

                GROUP BY s.department

                ORDER BY s.department
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        statement.executeQuery()
        ) {

            while (rs.next()) {

                int total =
                        rs.getInt(
                                "total_students"
                        );

                int placed =
                        rs.getInt(
                                "placed_students"
                        );

                double percentage =
                        total == 0
                                ? 0
                                : (
                                placed * 100.0
                                        / total
                        );

                result.add(
                        new Object[]{

                                rs.getString(
                                        "department"
                                ),

                                total,

                                placed,

                                percentage
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }


    // =========================================================
    // COMPANY-WISE PLACEMENT
    // =========================================================

    public List<Object[]> getCompanyStatistics() {

        List<Object[]> result =
                new ArrayList<>();

        String sql = """
                SELECT
                    c.company_name,

                    COUNT(
                        DISTINCT a.student_id
                    ) AS applicants,

                    COUNT(
                        DISTINCT
                        CASE
                            WHEN a.status = 'SELECTED'
                            THEN a.student_id
                        END
                    ) AS selected_students,

                    COALESCE(
                        MAX(r.ctc),
                        0
                    ) AS package

                FROM companies c

                LEFT JOIN applications a
                    ON c.company_id =
                       a.company_id

                LEFT JOIN placement_drives d
                    ON a.drive_id =
                       d.drive_id

                LEFT JOIN company_requirements r
                    ON d.requirement_id =
                       r.requirement_id

                GROUP BY
                    c.company_id,
                    c.company_name

                ORDER BY
                    selected_students DESC,
                    c.company_name
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        statement.executeQuery()
        ) {

            while (rs.next()) {

                result.add(
                        new Object[]{

                                rs.getString(
                                        "company_name"
                                ),

                                rs.getInt(
                                        "applicants"
                                ),

                                rs.getInt(
                                        "selected_students"
                                ),

                                rs.getBigDecimal(
                                        "package"
                                )
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }


    // =========================================================
    // FIVE-YEAR STATISTICS
    // =========================================================

    public List<Object[]> getFiveYearStatistics() {

        List<Object[]> result =
                new ArrayList<>();

        String sql = """
                SELECT
                    academic_year,
                    total_students,
                    students_placed,
                    placement_percentage,
                    highest_package,
                    average_package,
                    total_companies

                FROM placement_statistics

                ORDER BY academic_year
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        statement.executeQuery()
        ) {

            while (rs.next()) {

                result.add(
                        new Object[]{

                                rs.getString(
                                        "academic_year"
                                ),

                                rs.getInt(
                                        "total_students"
                                ),

                                rs.getInt(
                                        "students_placed"
                                ),

                                rs.getBigDecimal(
                                        "placement_percentage"
                                ),

                                rs.getBigDecimal(
                                        "highest_package"
                                ),

                                rs.getBigDecimal(
                                        "average_package"
                                ),

                                rs.getInt(
                                        "total_companies"
                                )
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }
}