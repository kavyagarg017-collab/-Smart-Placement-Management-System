package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EligibilityDAO {

    public Object[] getStudentDetails(String username) {

        String sql = """
                SELECT
                    s.student_id,
                    s.department,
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

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            ResultSet resultSet =
                    statement.executeQuery();

            if (resultSet.next()) {

                return new Object[]{
                        resultSet.getInt("student_id"),
                        resultSet.getString("department"),
                        resultSet.getInt("batch_year"),
                        resultSet.getDouble("tenth_percentage"),
                        resultSet.getDouble("twelfth_percentage"),
                        resultSet.getDouble("cgpa"),
                        resultSet.getInt("active_backlogs"),
                        resultSet.getInt("total_backlogs")
                };
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    public List<String> getStudentSkills(String username) {

        List<String> skills = new ArrayList<>();

        String sql = """
                SELECT ss.skill_name
                FROM student_skills ss
                JOIN students s
                    ON ss.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            ResultSet resultSet =
                    statement.executeQuery();

            while (resultSet.next()) {

                skills.add(
                        resultSet.getString("skill_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return skills;
    }


    public List<Object[]> getCompanyRequirements() {

        List<Object[]> requirements =
                new ArrayList<>();

        String sql = """
                SELECT
                    r.requirement_id,
                    c.company_id,
                    c.company_name,
                    r.job_role,
                    r.min_cgpa,
                    r.min_tenth,
                    r.min_twelfth,
                    r.max_active_backlogs,
                    r.max_total_backlogs,
                    r.graduation_year,
                    r.eligible_departments,
                    r.required_skills
                FROM companies c
                JOIN company_requirements r
                    ON c.company_id = r.company_id
                WHERE c.status = 'ACTIVE'
                ORDER BY c.company_name
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                requirements.add(new Object[]{

                        resultSet.getInt("requirement_id"),

                        resultSet.getInt("company_id"),

                        resultSet.getString("company_name"),

                        resultSet.getString("job_role"),

                        resultSet.getDouble("min_cgpa"),

                        resultSet.getDouble("min_tenth"),

                        resultSet.getDouble("min_twelfth"),

                        resultSet.getInt("max_active_backlogs"),

                        resultSet.getInt("max_total_backlogs"),

                        resultSet.getObject("graduation_year"),

                        resultSet.getString(
                                "eligible_departments"
                        ),

                        resultSet.getString(
                                "required_skills"
                        )
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requirements;
    }
}