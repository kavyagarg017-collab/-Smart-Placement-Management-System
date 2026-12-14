package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementEligibilityDAO {

    // =========================================================
    // GET COMPANIES
    // =========================================================

    public List<Object[]> getCompanies() {

        List<Object[]> companies =
                new ArrayList<>();

        String sql = """
                SELECT company_id, company_name
                FROM companies
                WHERE status = 'ACTIVE'
                ORDER BY company_name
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
    // GET REQUIREMENTS
    // =========================================================

    public List<Object[]> getRequirements(
            int companyId
    ) {

        List<Object[]> requirements =
                new ArrayList<>();

        String sql = """
                SELECT
                    requirement_id,
                    job_role,
                    min_cgpa,
                    min_tenth,
                    min_twelfth,
                    max_active_backlogs,
                    max_total_backlogs,
                    graduation_year,
                    eligible_departments,
                    required_skills,
                    preferred_skills,
                    ctc,
                    vacancies
                FROM company_requirements
                WHERE company_id = ?
                ORDER BY job_role
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    companyId
            );

            ResultSet rs =
                    statement.executeQuery();

            while (rs.next()) {

                requirements.add(
                        new Object[]{

                                rs.getInt(
                                        "requirement_id"
                                ),

                                rs.getString(
                                        "job_role"
                                ),

                                rs.getBigDecimal(
                                        "min_cgpa"
                                ),

                                rs.getBigDecimal(
                                        "min_tenth"
                                ),

                                rs.getBigDecimal(
                                        "min_twelfth"
                                ),

                                rs.getInt(
                                        "max_active_backlogs"
                                ),

                                rs.getInt(
                                        "max_total_backlogs"
                                ),

                                rs.getObject(
                                        "graduation_year"
                                ),

                                rs.getString(
                                        "eligible_departments"
                                ),

                                rs.getString(
                                        "required_skills"
                                ),

                                rs.getString(
                                        "preferred_skills"
                                ),

                                rs.getBigDecimal(
                                        "ctc"
                                ),

                                rs.getInt(
                                        "vacancies"
                                )
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return requirements;
    }


    // =========================================================
    // GET STUDENTS
    // =========================================================

    public List<Object[]> getStudents() {

        List<Object[]> students =
                new ArrayList<>();

        String sql = """
                SELECT
                    s.student_id,
                    s.registration_no,
                    s.name,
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

                    COALESCE(
                        (
                            SELECT GROUP_CONCAT(
                                ss.skill_name
                                SEPARATOR ', '
                            )
                            FROM student_skills ss
                            WHERE ss.student_id =
                                  s.student_id
                        ),
                        ''
                    ) AS skills

                FROM students s

                ORDER BY s.name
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

                students.add(
                        new Object[]{

                                rs.getInt(
                                        "student_id"
                                ),

                                rs.getString(
                                        "registration_no"
                                ),

                                rs.getString(
                                        "name"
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

                                rs.getObject(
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

                                rs.getString(
                                        "skills"
                                )
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return students;
    }
}