package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentSkillsDAO {

    // ================= GET ALL SKILLS =================

    public List<Object[]> getSkills(String username) {

        List<Object[]> skills = new ArrayList<>();

        String sql = """
                SELECT
                    ss.skill_id,
                    ss.skill_name,
                    ss.skill_level
                FROM student_skills ss
                JOIN students s
                    ON ss.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                ORDER BY ss.skill_name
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

                skills.add(new Object[]{
                        resultSet.getInt("skill_id"),
                        resultSet.getString("skill_name"),
                        resultSet.getString("skill_level")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return skills;
    }


    // ================= ADD SKILL =================

    public boolean addSkill(
            String username,
            String skillName,
            String skillLevel) {

        String findStudentSql = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String checkSql = """
                SELECT skill_id
                FROM student_skills
                WHERE student_id = ?
                AND LOWER(skill_name) = LOWER(?)
                """;

        String insertSql = """
                INSERT INTO student_skills
                (
                    student_id,
                    skill_name,
                    skill_level
                )
                VALUES (?, ?, ?)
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


            // Check duplicate skill

            try (
                    PreparedStatement checkStatement =
                            connection.prepareStatement(checkSql)
            ) {

                checkStatement.setInt(1, studentId);
                checkStatement.setString(2, skillName);

                ResultSet resultSet =
                        checkStatement.executeQuery();

                if (resultSet.next()) {
                    return false;
                }
            }


            // Insert skill

            try (
                    PreparedStatement insertStatement =
                            connection.prepareStatement(
                                    insertSql
                            )
            ) {

                insertStatement.setInt(1, studentId);
                insertStatement.setString(2, skillName);
                insertStatement.setString(3, skillLevel);

                return insertStatement.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= UPDATE SKILL =================

    public boolean updateSkill(
            int skillId,
            String skillName,
            String skillLevel) {

        String sql = """
                UPDATE student_skills
                SET
                    skill_name = ?,
                    skill_level = ?
                WHERE skill_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, skillName);
            statement.setString(2, skillLevel);
            statement.setInt(3, skillId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= DELETE SKILL =================

    public boolean deleteSkill(int skillId) {

        String sql = """
                DELETE FROM student_skills
                WHERE skill_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, skillId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}