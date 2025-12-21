package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Answers;
import database2.quizproject.classes.Options;
import database2.quizproject.util.DbConnection;

public class AnswersDAO {

    // database connect
    private DbConnection db;
    public AnswersDAO(DbConnection db) {
        this.db = db;
    }

    /**
     * takes in an Answers object and adds it to the database
     * method @returns void
     */
    public void addMultiple(Answers answer) {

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

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * takes in an Answers object and adds it to the database
     * method @returns void
     */
    public void addShortAnswer(Answers answer) {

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

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * takes in a questionId and an attempt string and checks if the attempt matches the correct answer
     * method @returns boolean
     */
    public boolean isShortCorrect(int questionId, String attempt) {

        String sql = "SELECT 1 FROM answers WHERE question_id = ? AND answer_text ILIKE ?";
        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, questionId);
            ps.setString(2, attempt);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    /**
     * takes in a questionId and an attempt int and checks if the attempt matches the correct answer
     * method @returns boolean
     */
    public boolean isMultipleCorrect(int questionId, int attempt) {
        String sql = "SELECT 1 FROM options WHERE question_id = ? AND option_id = ? AND is_correct = TRUE";
        
        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);
            ps.setInt(2, attempt);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }


    /**
     * takes in a questionId and returns a list of options for that question
     * method @returns List<Options>
     */
    public List<Options> getOptionsByQuestion(int questionId) {
    List<Options> options = new ArrayList<>();
    String sql = "SELECT option_id, question_id, option_text, is_correct FROM options WHERE question_id = ?";

        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ) {

            ps.setInt(1, questionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                options.add(new Options(
                    rs.getInt("option_id"),
                    rs.getInt("question_id"),
                    rs.getString("option_text"),
                    rs.getBoolean("is_correct")
                ));
            }
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return options;
    }
    
}
