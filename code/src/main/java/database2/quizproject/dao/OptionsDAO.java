package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Options;
import database2.quizproject.util.DbConnection;

public class OptionsDAO {

    // database connect
    private DbConnection db;
    public OptionsDAO(DbConnection db) {
        this.db = db;
    }

    // Create option
    public void addOption(Options option) throws SQLException {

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
        }
    }

    // Delete option
    public void deleteOption(int optionId) throws SQLException {

        // validation
        if (optionId <= 0) {
            throw new IllegalArgumentException("Invalid option id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM options WHERE option_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, optionId);
            ps.executeUpdate();
        }
    }

    // Find option_text
    public List<Options> findOption(String find) throws SQLException {

        if (find == null || find.trim().isEmpty()) {
            throw new IllegalArgumentException("Search cant be empty!");
        }

        List<Options> results = new ArrayList<>();
        String sql = "SELECT * FROM options WHERE option_text ILIKE ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + find + "%");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    results.add(new Options(
                        rs.getInt("option_id"),
                        rs.getInt("question_id"),
                        rs.getString("option_text"),
                        rs.getBoolean("is_correct")
                    ));
                }
            }

        return results;
    }

    // List all options
    public List<Options> getAllOptions() throws SQLException {

        List<Options> options = new ArrayList<>();
        String sql = "SELECT * FROM options ORDER BY option_id";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    options.add(new Options(
                        rs.getInt("option_id"),
                        rs.getInt("question_id"),
                        rs.getString("option_text"),
                        rs.getBoolean("is_correct")
                    ));
                }
            }

        return options;
    }
    
}
