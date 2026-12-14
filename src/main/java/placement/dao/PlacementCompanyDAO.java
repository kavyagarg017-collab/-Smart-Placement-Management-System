package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementCompanyDAO {

    // =========================================================
    // GET COMPANIES
    // =========================================================

    public List<Object[]> getCompanies(String search) {

        List<Object[]> companies = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
                SELECT
                    c.company_id,
                    c.company_name,
                    c.industry,
                    c.website,
                    c.company_email,
                    c.hr_name,
                    c.hr_email,
                    c.hr_phone,
                    c.location,
                    c.description,
                    c.status
                FROM companies c
                WHERE 1 = 1
                """);

        List<Object> parameters = new ArrayList<>();

        if (search != null && !search.trim().isEmpty()) {

            sql.append("""
                    AND (
                        LOWER(c.company_name) LIKE ?
                        OR LOWER(c.industry) LIKE ?
                        OR LOWER(c.location) LIKE ?
                    )
                    """);

            String value =
                    "%" + search.trim().toLowerCase() + "%";

            parameters.add(value);
            parameters.add(value);
            parameters.add(value);
        }

        sql.append("""
                ORDER BY c.company_name ASC
                """);

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
                                sql.toString()
                        )
        ) {

            for (int i = 0; i < parameters.size(); i++) {
                statement.setObject(
                        i + 1,
                        parameters.get(i)
                );
            }

            ResultSet rs =
                    statement.executeQuery();

            while (rs.next()) {

                companies.add(new Object[]{
                        rs.getInt("company_id"),
                        rs.getString("company_name"),
                        rs.getString("industry"),
                        rs.getString("website"),
                        rs.getString("company_email"),
                        rs.getString("hr_name"),
                        rs.getString("hr_email"),
                        rs.getString("hr_phone"),
                        rs.getString("location"),
                        rs.getString("description"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return companies;
    }


    // =========================================================
    // GET COMPANY DETAILS
    // =========================================================

    public Object[] getCompany(int companyId) {

        String sql = """
                SELECT
                    company_id,
                    company_name,
                    industry,
                    website,
                    company_email,
                    hr_name,
                    hr_email,
                    hr_phone,
                    location,
                    description,
                    status
                FROM companies
                WHERE company_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);

            ResultSet rs =
                    statement.executeQuery();

            if (rs.next()) {

                return new Object[]{
                        rs.getInt("company_id"),
                        rs.getString("company_name"),
                        rs.getString("industry"),
                        rs.getString("website"),
                        rs.getString("company_email"),
                        rs.getString("hr_name"),
                        rs.getString("hr_email"),
                        rs.getString("hr_phone"),
                        rs.getString("location"),
                        rs.getString("description"),
                        rs.getString("status")
                };
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // GET COMPANY REQUIREMENTS
    // =========================================================

    public List<Object[]> getRequirements(int companyId) {

        List<Object[]> requirements =
                new ArrayList<>();

        String sql = """
                SELECT
                    requirement_id,
                    job_role,
                    job_description,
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
                ORDER BY requirement_id
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);

            ResultSet rs =
                    statement.executeQuery();

            while (rs.next()) {

                requirements.add(new Object[]{
                        rs.getInt("requirement_id"),
                        rs.getString("job_role"),
                        rs.getString("job_description"),
                        rs.getBigDecimal("min_cgpa"),
                        rs.getBigDecimal("min_tenth"),
                        rs.getBigDecimal("min_twelfth"),
                        rs.getInt("max_active_backlogs"),
                        rs.getInt("max_total_backlogs"),
                        rs.getObject("graduation_year"),
                        rs.getString("eligible_departments"),
                        rs.getString("required_skills"),
                        rs.getString("preferred_skills"),
                        rs.getBigDecimal("ctc"),
                        rs.getInt("vacancies")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requirements;
    }


    // =========================================================
    // ADD COMPANY
    // =========================================================

    public boolean addCompany(
            String companyName,
            String industry,
            String website,
            String companyEmail,
            String hrName,
            String hrEmail,
            String hrPhone,
            String location,
            String description
    ) {

        String sql = """
                INSERT INTO companies
                (
                    company_name,
                    industry,
                    website,
                    company_email,
                    hr_name,
                    hr_email,
                    hr_phone,
                    location,
                    description,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'ACTIVE')
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, companyName);
            statement.setString(2, industry);
            statement.setString(3, website);
            statement.setString(4, companyEmail);
            statement.setString(5, hrName);
            statement.setString(6, hrEmail);
            statement.setString(7, hrPhone);
            statement.setString(8, location);
            statement.setString(9, description);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // UPDATE COMPANY
    // =========================================================

    public boolean updateCompany(
            int companyId,
            String companyName,
            String industry,
            String website,
            String companyEmail,
            String hrName,
            String hrEmail,
            String hrPhone,
            String location,
            String description,
            String status
    ) {

        String sql = """
                UPDATE companies
                SET
                    company_name = ?,
                    industry = ?,
                    website = ?,
                    company_email = ?,
                    hr_name = ?,
                    hr_email = ?,
                    hr_phone = ?,
                    location = ?,
                    description = ?,
                    status = ?
                WHERE company_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, companyName);
            statement.setString(2, industry);
            statement.setString(3, website);
            statement.setString(4, companyEmail);
            statement.setString(5, hrName);
            statement.setString(6, hrEmail);
            statement.setString(7, hrPhone);
            statement.setString(8, location);
            statement.setString(9, description);
            statement.setString(10, status);
            statement.setInt(11, companyId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // DELETE COMPANY
    // =========================================================

    public boolean deleteCompany(int companyId) {

        String sql = """
                DELETE FROM companies
                WHERE company_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // ADD REQUIREMENT
    // =========================================================

    public boolean addRequirement(
            int companyId,
            String jobRole,
            String jobDescription,
            double minCgpa,
            double minTenth,
            double minTwelfth,
            int maxActiveBacklogs,
            int maxTotalBacklogs,
            Integer graduationYear,
            String eligibleDepartments,
            String requiredSkills,
            String preferredSkills,
            double ctc,
            int vacancies
    ) {

        String sql = """
                INSERT INTO company_requirements
                (
                    company_id,
                    job_role,
                    job_description,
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
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, companyId);
            statement.setString(2, jobRole);
            statement.setString(3, jobDescription);
            statement.setDouble(4, minCgpa);
            statement.setDouble(5, minTenth);
            statement.setDouble(6, minTwelfth);
            statement.setInt(7, maxActiveBacklogs);
            statement.setInt(8, maxTotalBacklogs);

            if (graduationYear == null) {
                statement.setNull(
                        9,
                        Types.INTEGER
                );
            } else {
                statement.setInt(
                        9,
                        graduationYear
                );
            }

            statement.setString(
                    10,
                    eligibleDepartments
            );

            statement.setString(
                    11,
                    requiredSkills
            );

            statement.setString(
                    12,
                    preferredSkills
            );

            statement.setDouble(13, ctc);
            statement.setInt(14, vacancies);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // DELETE REQUIREMENT
    // =========================================================

    public boolean deleteRequirement(
            int requirementId
    ) {

        String sql = """
                DELETE FROM company_requirements
                WHERE requirement_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    requirementId
            );

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}