package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Answers;
import database2.quizproject.util.DbConnection;

public class AnswersDAO {

    // database connect
    private DbConnection db;
    public AnswersDAO(DbConnection db) {
        this.db = db;
    }

    // add answer
    public void addMultiple(Answers answer) throws SQLException {

        // validation
        if (answer == null) {
            throw new IllegalArgumentException("Answer cant be null.");
        }

        // query
        String sql = "INSERT INTO answers (question_id, option_id, answer_text) VALUES (?, ?, ?)";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                // might have to add some validation here
                ps.setInt(1, answer.getQuestionId());
                ps.setInt(2, answer.getOptionId());
                ps.setString(3, answer.getAnswer());

            ps.executeUpdate();

           
        }
    }

    // add answer
    public void addShortAnswer(Answers answer) throws SQLException {

        // validation
        if (answer == null) {
            throw new IllegalArgumentException("Answer cant be null.");
        }

        // query
        String sql = "INSERT INTO answers (question_id, answer_text) VALUES (?, ?)";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                // might have to add some validation here
                ps.setInt(1, answer.getQuestionId());
                ps.setString(2, answer.getAnswer());

            ps.executeUpdate();

           
        }
    }

    // Delete answer
        // should probably add question removal too, if i remove an answer
    public void deleteAnswer(int answerId) throws SQLException {

        // validation
        if (answerId <= 0) {
            throw new IllegalArgumentException("Invalid answer id. Must be 1 and up.");
        }

        // query
        String sql = "DELETE FROM answers WHERE answer_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, answerId);
            ps.executeUpdate();
        }
    }

    // getanswer by id
    public Answers getAnswerById(int answerId) throws SQLException {

        // validation
        if (answerId <= 0) {
            throw new IllegalArgumentException("AnswerID invalid!");
        }

        // query
        String sql = "SELECT * FROM answers WHERE answer_id = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, answerId);
                ResultSet rs = ps.executeQuery();

                // Huge bug i couldnt fix in time! i cant use my constructor? so im temporarily using the empty one
                if (rs.next()) {
                    return new Answers(
                    );
                }

               
            }

        return null;
    }

    // List all answers
    public List<Answers> getAllAnswers() throws SQLException {
        List<Answers> answers = new ArrayList<>();
        String sql = "SELECT * FROM answers ORDER BY answer_id";
        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // same issue here for the constrcutor so im keeping it blank

                    // answers.add(new Answer(
                   // ));
                }
            }

        return answers;
    }
    
}
