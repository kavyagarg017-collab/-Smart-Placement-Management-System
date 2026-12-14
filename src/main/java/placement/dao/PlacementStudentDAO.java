package placement.dao;

import placement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlacementStudentDAO {

    // =========================================================
    // GET ALL / FILTERED STUDENTS
    // =========================================================

    public List<Object[]> getStudents(
            String search,
            String department,
            String batchYear,
            String minCgpa
    ) {

        List<Object[]> students = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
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
                    s.total_backlogs
                FROM students s
                WHERE 1 = 1
                """);

        List<Object> parameters = new ArrayList<>();

        // Search
        if (search != null && !search.trim().isEmpty()) {

            sql.append("""
                    AND (
                        LOWER(s.name) LIKE ?
                        OR LOWER(s.registration_no) LIKE ?
                        OR LOWER(s.email) LIKE ?
                    )
                    """);

            String value = "%" + search.trim().toLowerCase() + "%";

            parameters.add(value);
            parameters.add(value);
            parameters.add(value);
        }

        // Department
        if (department != null
                && !department.equals("ALL DEPARTMENTS")
                && !department.trim().isEmpty()) {

            sql.append(" AND s.department = ? ");
            parameters.add(department);
        }

        // Batch
        if (batchYear != null && !batchYear.trim().isEmpty()) {

            try {
                int year = Integer.parseInt(batchYear.trim());

                sql.append(" AND s.batch_year = ? ");
                parameters.add(year);

            } catch (NumberFormatException ignored) {
                // Ignore invalid batch year
            }
        }

        // Minimum CGPA
        if (minCgpa != null && !minCgpa.trim().isEmpty()) {

            try {
                double cgpa = Double.parseDouble(minCgpa.trim());

                sql.append(" AND s.cgpa >= ? ");
                parameters.add(cgpa);

            } catch (NumberFormatException ignored) {
                // Ignore invalid CGPA
            }
        }

        sql.append(" ORDER BY s.name ASC ");

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql.toString())
        ) {

            for (int i = 0; i < parameters.size(); i++) {
                statement.setObject(i + 1, parameters.get(i));
            }

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                students.add(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("registration_no"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department"),
                        rs.getString("section"),
                        rs.getObject("batch_year"),
                        rs.getObject("tenth_percentage"),
                        rs.getObject("twelfth_percentage"),
                        rs.getObject("cgpa"),
                        rs.getInt("active_backlogs"),
                        rs.getInt("total_backlogs")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }


    // =========================================================
    // GET DEPARTMENTS
    // =========================================================

    public List<String> getDepartments() {

        List<String> departments = new ArrayList<>();

        String sql = """
                SELECT DISTINCT department
                FROM students
                WHERE department IS NOT NULL
                AND department <> ''
                ORDER BY department
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()
        ) {

            while (rs.next()) {
                departments.add(rs.getString("department"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return departments;
    }


    // =========================================================
    // GET COMPLETE STUDENT PROFILE
    // =========================================================

    public Object[] getStudentDetails(int studentId) {

        String sql = """
                SELECT
                    student_id,
                    user_id,
                    registration_no,
                    name,
                    email,
                    phone,
                    department,
                    section,
                    batch_year,
                    tenth_percentage,
                    twelfth_percentage,
                    cgpa,
                    active_backlogs,
                    total_backlogs
                FROM students
                WHERE student_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {

                return new Object[]{
                        rs.getInt("student_id"),
                        rs.getInt("user_id"),
                        rs.getString("registration_no"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department"),
                        rs.getString("section"),
                        rs.getObject("batch_year"),
                        rs.getObject("tenth_percentage"),
                        rs.getObject("twelfth_percentage"),
                        rs.getObject("cgpa"),
                        rs.getInt("active_backlogs"),
                        rs.getInt("total_backlogs")
                };
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // GET DEVELOPER LINKS
    // =========================================================

    public List<String[]> getStudentLinks(int studentId) {

        List<String[]> links = new ArrayList<>();

        String sql = """
                SELECT
                    github_url,
                    linkedin_url,
                    leetcode_url,
                    hackerrank_url,
                    codechef_url,
                    codeforces_url,
                    portfolio_url
                FROM student_links
                WHERE student_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {

                links.add(new String[]{
                        "GitHub",
                        safe(rs.getString("github_url"))
                });

                links.add(new String[]{
                        "LinkedIn",
                        safe(rs.getString("linkedin_url"))
                });

                links.add(new String[]{
                        "LeetCode",
                        safe(rs.getString("leetcode_url"))
                });

                links.add(new String[]{
                        "HackerRank",
                        safe(rs.getString("hackerrank_url"))
                });

                links.add(new String[]{
                        "CodeChef",
                        safe(rs.getString("codechef_url"))
                });

                links.add(new String[]{
                        "Codeforces",
                        safe(rs.getString("codeforces_url"))
                });

                links.add(new String[]{
                        "Portfolio",
                        safe(rs.getString("portfolio_url"))
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return links;
    }


    // =========================================================
    // GET SKILLS
    // =========================================================

    public List<String[]> getSkills(int studentId) {

        List<String[]> skills = new ArrayList<>();

        String sql = """
                SELECT skill_name, skill_level
                FROM student_skills
                WHERE student_id = ?
                ORDER BY skill_name
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                skills.add(new String[]{
                        safe(rs.getString("skill_name")),
                        safe(rs.getString("skill_level"))
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return skills;
    }


    // =========================================================
    // GET PROJECTS
    // =========================================================

    public List<String[]> getProjects(int studentId) {

        List<String[]> projects = new ArrayList<>();

        String sql = """
                SELECT
                    project_name,
                    description,
                    technologies,
                    role,
                    team_size,
                    github_url,
                    live_demo_url
                FROM student_projects
                WHERE student_id = ?
                ORDER BY project_name
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                projects.add(new String[]{
                        safe(rs.getString("project_name")),
                        safe(rs.getString("description")),
                        safe(rs.getString("technologies")),
                        safe(rs.getString("role")),
                        String.valueOf(rs.getObject("team_size")),
                        safe(rs.getString("github_url")),
                        safe(rs.getString("live_demo_url"))
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return projects;
    }


    // =========================================================
    // GET CERTIFICATES
    // =========================================================

    public List<String[]> getCertificates(int studentId) {

        List<String[]> certificates = new ArrayList<>();

        String sql = """
                SELECT
                    certificate_name,
                    platform,
                    issuer,
                    issue_date,
                    credential_id,
                    certificate_url
                FROM certificates
                WHERE student_id = ?
                ORDER BY issue_date DESC
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                certificates.add(new String[]{
                        safe(rs.getString("certificate_name")),
                        safe(rs.getString("platform")),
                        safe(rs.getString("issuer")),
                        String.valueOf(rs.getDate("issue_date")),
                        safe(rs.getString("credential_id")),
                        safe(rs.getString("certificate_url"))
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return certificates;
    }


    // =========================================================
    // GET ACHIEVEMENTS
    // =========================================================

    public List<String[]> getAchievements(int studentId) {

        List<String[]> achievements = new ArrayList<>();

        String sql = """
                SELECT
                    achievement_type,
                    title,
                    organizer,
                    achievement_date,
                    position,
                    description
                FROM student_achievements
                WHERE student_id = ?
                ORDER BY achievement_date DESC
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {

                achievements.add(new String[]{
                        safe(rs.getString("achievement_type")),
                        safe(rs.getString("title")),
                        safe(rs.getString("organizer")),
                        String.valueOf(rs.getDate("achievement_date")),
                        safe(rs.getString("position")),
                        safe(rs.getString("description"))
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return achievements;
    }


    // =========================================================
    // DELETE STUDENT
    // =========================================================

    public boolean deleteStudent(int studentId) {

        String findUserSql = """
                SELECT user_id
                FROM students
                WHERE student_id = ?
                """;

        String deleteUserSql = """
                DELETE FROM users
                WHERE user_id = ?
                """;

        try (
                Connection connection = DBConnection.getConnection()
        ) {

            connection.setAutoCommit(false);

            int userId = -1;

            try (
                    PreparedStatement findStatement =
                            connection.prepareStatement(findUserSql)
            ) {

                findStatement.setInt(1, studentId);

                ResultSet rs = findStatement.executeQuery();

                if (rs.next()) {
                    userId = rs.getInt("user_id");
                }
            }

            if (userId == -1) {
                connection.rollback();
                return false;
            }

            /*
             * Deleting the user automatically deletes the student
             * because students.user_id has ON DELETE CASCADE.
             *
             * Student child records are also deleted through
             * students.student_id ON DELETE CASCADE.
             */

            try (
                    PreparedStatement deleteStatement =
                            connection.prepareStatement(deleteUserSql)
            ) {

                deleteStatement.setInt(1, userId);

                int rows = deleteStatement.executeUpdate();

                if (rows > 0) {
                    connection.commit();
                    return true;
                }
            }

            connection.rollback();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // SAFE STRING
    // =========================================================

    private String safe(String value) {

        if (value == null || value.trim().isEmpty()) {
            return "Not Provided";
        }

        return value;
    }
}