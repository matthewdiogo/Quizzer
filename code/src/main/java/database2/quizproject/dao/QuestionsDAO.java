package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Options;
import database2.quizproject.classes.Questions;
import database2.quizproject.util.DbConnection;

public class QuestionsDAO {


    // database connect
    private DbConnection db;
    public QuestionsDAO(DbConnection db) {
        this.db = db;
    }

    
    /**
     * takes in a Questions object and adds it to the database
     * method @returns void
     */
    public void addQuestion(Questions question) {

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
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * takes in a userId and returns a list of Questions created by that user
     * method @returns list of Questions by specific user
     */
    public List<Questions> getQuestionsByUser(int userId) {

        List<Questions> question = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE created_by = ? ORDER BY question_id";

        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    question.add(new Questions(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("question_type"),
                        rs.getInt("created_by")
                    ));
                }
            } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return question;
    }


    /**
     * takes in a quizId and questionId and adds the question to the quiz
     * method @returns boolean
     */
    public boolean addQuestionToQuiz(int quizId, int questionId) {

        // Check if already exists
        String check = "SELECT 1 FROM quiz_questions WHERE quiz_id = ? AND question_id = ?";
        String insert = "INSERT INTO quiz_questions (quiz_id, question_id) VALUES (?, ?)";
        try (Connection conn = db.getConnection();
            PreparedStatement checkPS = conn.prepareStatement(check);
            PreparedStatement insertPS = conn.prepareStatement(insert)) {

                // execute check
                checkPS.setInt(1, quizId);
                checkPS.setInt(2, questionId);
                ResultSet rs = checkPS.executeQuery();

                if (rs.next()) {
                    return true;
                } else {
                    insertPS.setInt(1, quizId);
                    insertPS.setInt(2, questionId);
                    insertPS.executeUpdate();
                    return false;
                }
            
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }


    /**
     * takes in a quizId and questionId and removes the question from the quiz
     * method @returns void
     */
    public void removeQuestionFromQuiz(int quizId, int questionId) {
        String sql = "DELETE FROM quiz_questions WHERE quiz_id = ? AND question_id = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quizId);
            ps.setInt(2, questionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * takes in an Options object and adds it to the database
     * method @returns void
     */
    public void addOption(Options option) {

        // validation, should probably add more later
        if (option == null) {
            throw new IllegalArgumentException("option cant be null.");
        }

        // query
        String sql = "INSERT INTO options (question_id, option_text, is_correct) VALUES (?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, option.getQuestionId());
                ps.setString(2, option.getOptionText());
                ps.setBoolean(3, option.getCorrect());
                ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    
}
