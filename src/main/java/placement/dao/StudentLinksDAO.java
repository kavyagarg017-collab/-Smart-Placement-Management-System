package placement.dao;

import placement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentLinksDAO {

    public ResultSet getStudentLinks(String username)
            throws Exception {

        String sql = """
                SELECT
                    sl.github_url,
                    sl.linkedin_url,
                    sl.leetcode_url,
                    sl.hackerrank_url,
                    sl.codechef_url,
                    sl.codeforces_url,
                    sl.portfolio_url
                FROM student_links sl
                JOIN students s
                    ON sl.student_id = s.student_id
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, username);

        return statement.executeQuery();
    }


    public boolean saveStudentLinks(
            String username,
            String github,
            String linkedin,
            String leetcode,
            String hackerrank,
            String codechef,
            String codeforces,
            String portfolio) {

        String findStudentSql = """
                SELECT s.student_id
                FROM students s
                JOIN users u
                    ON s.user_id = u.user_id
                WHERE u.username = ?
                """;

        String checkSql = """
                SELECT link_id
                FROM student_links
                WHERE student_id = ?
                """;

        String insertSql = """
                INSERT INTO student_links
                (
                    student_id,
                    github_url,
                    linkedin_url,
                    leetcode_url,
                    hackerrank_url,
                    codechef_url,
                    codeforces_url,
                    portfolio_url
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        String updateSql = """
                UPDATE student_links
                SET
                    github_url = ?,
                    linkedin_url = ?,
                    leetcode_url = ?,
                    hackerrank_url = ?,
                    codechef_url = ?,
                    codeforces_url = ?,
                    portfolio_url = ?
                WHERE student_id = ?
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

            try (
                    PreparedStatement checkStatement =
                            connection.prepareStatement(checkSql)
            ) {

                checkStatement.setInt(1, studentId);

                ResultSet linkResult =
                        checkStatement.executeQuery();

                if (linkResult.next()) {

                    try (
                            PreparedStatement updateStatement =
                                    connection.prepareStatement(
                                            updateSql
                                    )
                    ) {

                        updateStatement.setString(1, github);
                        updateStatement.setString(2, linkedin);
                        updateStatement.setString(3, leetcode);
                        updateStatement.setString(4, hackerrank);
                        updateStatement.setString(5, codechef);
                        updateStatement.setString(6, codeforces);
                        updateStatement.setString(7, portfolio);
                        updateStatement.setInt(8, studentId);

                        return updateStatement.executeUpdate() > 0;
                    }

                } else {

                    try (
                            PreparedStatement insertStatement =
                                    connection.prepareStatement(
                                            insertSql
                                    )
                    ) {

                        insertStatement.setInt(1, studentId);
                        insertStatement.setString(2, github);
                        insertStatement.setString(3, linkedin);
                        insertStatement.setString(4, leetcode);
                        insertStatement.setString(5, hackerrank);
                        insertStatement.setString(6, codechef);
                        insertStatement.setString(7, codeforces);
                        insertStatement.setString(8, portfolio);

                        return insertStatement.executeUpdate() > 0;
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}