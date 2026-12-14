package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentProjectsDAO {

    // ================= GET PROJECTS =================

    public List<Object[]> getProjects(String username) {

        List<Object[]> projects = new ArrayList<>();

        String sql = """
                SELECT
                    p.project_id,
                    p.project_name,
                    p.description,
                    p.technologies,
                    p.role,
                    p.team_size,
                    p.github_url,
                    p.live_demo_url
                FROM student_projects p
                JOIN students s
                    ON p.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                ORDER BY p.project_id DESC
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

                projects.add(new Object[]{
                        resultSet.getInt("project_id"),
                        resultSet.getString("project_name"),
                        resultSet.getString("description"),
                        resultSet.getString("technologies"),
                        resultSet.getString("role"),
                        resultSet.getInt("team_size"),
                        resultSet.getString("github_url"),
                        resultSet.getString("live_demo_url")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return projects;
    }


    // ================= ADD PROJECT =================

    public boolean addProject(
            String username,
            String projectName,
            String description,
            String technologies,
            String role,
            int teamSize,
            String githubUrl,
            String liveDemoUrl) {

        String findStudentSql = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String insertSql = """
                INSERT INTO student_projects
                (
                    student_id,
                    project_name,
                    description,
                    technologies,
                    role,
                    team_size,
                    github_url,
                    live_demo_url
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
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

            ResultSet resultSet =
                    findStatement.executeQuery();

            if (!resultSet.next()) {
                return false;
            }

            int studentId =
                    resultSet.getInt("student_id");


            try (
                    PreparedStatement statement =
                            connection.prepareStatement(
                                    insertSql
                            )
            ) {

                statement.setInt(1, studentId);
                statement.setString(2, projectName);
                statement.setString(3, description);
                statement.setString(4, technologies);
                statement.setString(5, role);
                statement.setInt(6, teamSize);
                statement.setString(7, githubUrl);
                statement.setString(8, liveDemoUrl);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= UPDATE PROJECT =================

    public boolean updateProject(
            int projectId,
            String projectName,
            String description,
            String technologies,
            String role,
            int teamSize,
            String githubUrl,
            String liveDemoUrl) {

        String sql = """
                UPDATE student_projects
                SET
                    project_name = ?,
                    description = ?,
                    technologies = ?,
                    role = ?,
                    team_size = ?,
                    github_url = ?,
                    live_demo_url = ?
                WHERE project_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, projectName);
            statement.setString(2, description);
            statement.setString(3, technologies);
            statement.setString(4, role);
            statement.setInt(5, teamSize);
            statement.setString(6, githubUrl);
            statement.setString(7, liveDemoUrl);
            statement.setInt(8, projectId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= DELETE PROJECT =================

    public boolean deleteProject(int projectId) {

        String sql = """
                DELETE FROM student_projects
                WHERE project_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, projectId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}