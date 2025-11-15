package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Scores;
import database2.quizproject.util.DbConnection;

public class ScoresDAO {

    // database connect
    private DbConnection db;
    public ScoresDAO(DbConnection db) {
        this.db = db;
    }

    // Log a score
    public void addScore(Scores score) throws SQLException {

        // validation, should probably add more later
        if (score == null) {
            throw new IllegalArgumentException("score cant be null.");
        }

        // query
        String sql = "INSERT INTO score (score_id, user_id, quiz_id, points, time_taken) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, score.getScoreId());
                ps.setInt(2, score.getUserId());
                ps.setInt(3, score.getQuizId());
                ps.setInt(4, score.getPoints());
                ps.setInt(5, score.getTime());
                ps.executeUpdate();
        }
    
    }

    // Delete a score (although not really needed, since were keeping all user history)
    public void deleteScore(int scoreId) throws SQLException {

        // validation
        if (scoreId <= 0) {
            throw new IllegalArgumentException("Invalid score id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM scores WHERE score_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, scoreId);
            ps.executeUpdate();
        }
    }

    // Return all scores, by a specific user
    public List<Scores> getScoresByUser(int user) throws SQLException {

        List<Scores> scoreList = new ArrayList<>();
        String sql = "SELECT * FROM scores WHERE user_id = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                // find all by user
                ps.setInt(1, user);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        scoreList.add(new Scores(
                            rs.getInt("score_id"),
                            rs.getInt("user_id"),
                            rs.getInt("quiz_id"),
                            rs.getInt("points"),
                            rs.getInt("time_taken")
                        ));
                    }
                }
        }

        return scoreList;
    }

    // Return top 3
    public List<Scores> getTop3() throws SQLException {

        List<Scores> scoreList = new ArrayList<>();
        String sql = "SELECT * FROM scores ORDER BY points DESC, time_taken ASC LIMIT 3";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                
                while (rs.next()) {
                    scoreList.add(new Scores(
                        rs.getInt("score_id"),
                        rs.getInt("user_id"),
                        rs.getInt("quiz_id"),
                        rs.getInt("points"),
                        rs.getInt("time_taken")
                    ));
                }
        }

        return scoreList;
    }

    // List all scores
    public List<Scores> getAllScores() throws SQLException {

        List<Scores> scoreList = new ArrayList<>();
        String sql = "SELECT * FROM scores ORDER BY score_id";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    scoreList.add(new Scores(
                        rs.getInt("score_id"),
                        rs.getInt("user_id"),
                        rs.getInt("quiz_id"),
                        rs.getInt("points"),
                        rs.getInt("time_taken")
                    ));
                }
            }

        return scoreList;
    }
    
}
