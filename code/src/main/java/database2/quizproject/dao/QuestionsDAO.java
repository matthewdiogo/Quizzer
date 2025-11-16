package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Questions;
import database2.quizproject.util.DbConnection;

public class QuestionsDAO {


    // database connect
    private DbConnection db;
    public QuestionsDAO(DbConnection db) {
        this.db = db;
    }

    // Create question
    public void addQuestion(Questions question) throws SQLException {

        // validation, should probably add more later
        if (question == null) {
            throw new IllegalArgumentException("question cant be null.");
        }

        // query
        String sql = "INSERT INTO questions (question_text, question_type, created_by) VALUES (?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, question.getQuestionText());
                ps.setString(2, question.getQuestionType());
                ps.setInt(3, question.createdBy());
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                question.setQuestionId(rs.getInt(1));
            }
        }
    
    }

    // Delete question
    public void deleteQuestion(int questionId) throws SQLException {

        // validation
        if (questionId <= 0) {
            throw new IllegalArgumentException("Invalid question id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM questions WHERE question_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, questionId);
            ps.executeUpdate();
        }
    }


    // Find question_text
    public List<Questions> findQuestion(String find) throws SQLException {

        if (find == null || find.trim().isEmpty()) {
            throw new IllegalArgumentException("Search cant be empty!");
        }

        List<Questions> results = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE question_text ILIKE ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + find + "%");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    results.add(new Questions(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("question_type"),
                        rs.getInt("created_by")
                    ));
                }
            }

        return results;
    }

    // List all questions
    public List<Questions> getAllQuestions() throws SQLException {

        List<Questions> question = new ArrayList<>();
        String sql = "SELECT * FROM questions ORDER BY question_id";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    question.add(new Questions(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("question_type"),
                        rs.getInt("created_by")
                    ));
                }
            }

        return question;
    }
    
}
