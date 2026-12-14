package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentAchievementsDAO {

    // ================= GET ACHIEVEMENTS =================

    public List<Object[]> getAchievements(String username) {

        List<Object[]> achievements =
                new ArrayList<>();

        String sql = """
                SELECT
                    a.achievement_id,
                    a.achievement_type,
                    a.title,
                    a.organizer,
                    a.achievement_date,
                    a.position,
                    a.description
                FROM student_achievements a
                JOIN students s
                    ON a.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                ORDER BY a.achievement_date DESC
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

                achievements.add(new Object[]{
                        resultSet.getInt("achievement_id"),
                        resultSet.getString(
                                "achievement_type"
                        ),
                        resultSet.getString("title"),
                        resultSet.getString("organizer"),
                        resultSet.getDate(
                                "achievement_date"
                        ),
                        resultSet.getString("position"),
                        resultSet.getString("description")
                });
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return achievements;
    }


    // ================= ADD =================

    public boolean addAchievement(
            String username,
            String achievementType,
            String title,
            String organizer,
            String achievementDate,
            String position,
            String description) {

        String findStudentSql = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String insertSql = """
                INSERT INTO student_achievements
                (
                    student_id,
                    achievement_type,
                    title,
                    organizer,
                    achievement_date,
                    position,
                    description
                )
                VALUES (?, ?, ?, ?, ?, ?, ?)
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
                statement.setString(2, achievementType);
                statement.setString(3, title);
                statement.setString(4, organizer);

                if (achievementDate.isEmpty()) {

                    statement.setNull(
                            5,
                            java.sql.Types.DATE
                    );

                } else {

                    statement.setDate(
                            5,
                            java.sql.Date.valueOf(
                                    achievementDate
                            )
                    );
                }

                statement.setString(6, position);
                statement.setString(7, description);

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= UPDATE =================

    public boolean updateAchievement(
            int achievementId,
            String achievementType,
            String title,
            String organizer,
            String achievementDate,
            String position,
            String description) {

        String sql = """
                UPDATE student_achievements
                SET
                    achievement_type = ?,
                    title = ?,
                    organizer = ?,
                    achievement_date = ?,
                    position = ?,
                    description = ?
                WHERE achievement_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, achievementType);
            statement.setString(2, title);
            statement.setString(3, organizer);

            if (achievementDate.isEmpty()) {

                statement.setNull(
                        4,
                        java.sql.Types.DATE
                );

            } else {

                statement.setDate(
                        4,
                        java.sql.Date.valueOf(
                                achievementDate
                        )
                );
            }

            statement.setString(5, position);
            statement.setString(6, description);
            statement.setInt(7, achievementId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ================= DELETE =================

    public boolean deleteAchievement(
            int achievementId) {

        String sql = """
                DELETE FROM student_achievements
                WHERE achievement_id = ?
                """;

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, achievementId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}