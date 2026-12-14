package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentCompaniesDAO {

    public List<Object[]> getActiveCompanies() {

        List<Object[]> companies = new ArrayList<>();

        String sql = """
                SELECT
                    c.company_id,
                    c.company_name,
                    c.industry,
                    c.website,
                    c.hr_name,
                    c.hr_email,
                    c.hr_phone,
                    c.location,
                    r.requirement_id,
                    r.job_role,
                    r.job_description,
                    r.min_cgpa,
                    r.min_tenth,
                    r.min_twelfth,
                    r.max_active_backlogs,
                    r.max_total_backlogs,
                    r.graduation_year,
                    r.eligible_departments,
                    r.required_skills,
                    r.preferred_skills,
                    r.ctc,
                    r.vacancies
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
                ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                companies.add(new Object[]{
                        resultSet.getInt("company_id"),
                        resultSet.getString("company_name"),
                        resultSet.getString("industry"),
                        resultSet.getString("website"),
                        resultSet.getString("hr_name"),
                        resultSet.getString("hr_email"),
                        resultSet.getString("hr_phone"),
                        resultSet.getString("location"),
                        resultSet.getInt("requirement_id"),
                        resultSet.getString("job_role"),
                        resultSet.getString("job_description"),
                        resultSet.getDouble("min_cgpa"),
                        resultSet.getDouble("min_tenth"),
                        resultSet.getDouble("min_twelfth"),
                        resultSet.getInt("max_active_backlogs"),
                        resultSet.getInt("max_total_backlogs"),
                        resultSet.getObject("graduation_year"),
                        resultSet.getString("eligible_departments"),
                        resultSet.getString("required_skills"),
                        resultSet.getString("preferred_skills"),
                        resultSet.getBigDecimal("ctc"),
                        resultSet.getInt("vacancies")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return companies;
    }
}