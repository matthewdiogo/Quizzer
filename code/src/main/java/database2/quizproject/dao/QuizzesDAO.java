package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Quizzes;
import database2.quizproject.util.DbConnection;

public class QuizzesDAO {

    // database connect
    private DbConnection db;
    public QuizzesDAO(DbConnection db) {
        this.db = db;
    }

    // Create quiz
    public void addQuiz(Quizzes quiz) throws SQLException {

        // validation, should probably add more later
        if (quiz == null) {
            throw new IllegalArgumentException("quiz cant be null.");
        }

        // query
        String sql = "INSERT INTO quizzes (quiz_id, title, createdBy) VALUES (?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, quiz.getQuizId());
                ps.setString(2, quiz.getTitle());
                ps.setInt(3, quiz.getCreatedby());
                ps.executeUpdate();
        }
    
    }

    // Delete quiz
    public void deleteQuiz(int quizId) throws SQLException {

        // validation
        if (quizId <= 0) {
            throw new IllegalArgumentException("Invalid quiz id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM quizzes WHERE quiz_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quizId);
            ps.executeUpdate();
        }
    }


    // Find all quizzes, created by a specific user
    public List<Quizzes> getQuizzesByUser(int user) throws SQLException {

        List<Quizzes> quizlist = new ArrayList<>();
        String sql = "SELECT * FROM quizzes WHERE created_by = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                // find all by user
                ps.setInt(1, user);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        quizlist.add(new Quizzes(
                            rs.getInt("quiz_id"),
                            rs.getString("title"),
                            rs.getInt("created_by")
                        ));
                    }
                }
        }

        return quizlist;
    }

    // List all quizzes
    public List<Quizzes> getAllQuizzess() throws SQLException {

        List<Quizzes> quizlist = new ArrayList<>();
        String sql = "SELECT * FROM quizzes ORDER BY quiz_id";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    quizlist.add(new Quizzes(
                        rs.getInt("quiz_id"),
                        rs.getString("title"),
                        rs.getInt("created_by")
                    ));
                }
            }

        return quizlist;
    }
    
}
