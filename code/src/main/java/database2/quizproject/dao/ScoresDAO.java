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


    /**
     * takes in userId, quizId, points, and time_taken and adds a score to the database
     */
    public void addScore(int userId, int quizId, int points, double time_taken) {

        String sql = "INSERT INTO scores (user_id, quiz_id, points, time_taken) VALUES (?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, quizId);
            ps.setInt(3, points);
            ps.setDouble(4, time_taken);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * takes in a userId and returns a list of Scores by that user
     */
    public List<Scores> getScoresByUser(int user) {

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
                            rs.getDouble("time_taken")
                        ));
                    }
                }
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return scoreList;
    }

    /**
     * takes in a quizId and returns a list of top 3 Scores for that quiz
     */
    public List<Scores> getTop3(int quizId) {

        List<Scores> scoreList = new ArrayList<>();
        String sql = "SELECT * FROM scores WHERE quiz_id = ? ORDER BY points DESC, time_taken ASC LIMIT 3";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

                // add quizid
                ps.setInt(1, quizId);
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    scoreList.add(new Scores(
                        rs.getInt("score_id"),
                        rs.getInt("user_id"),
                        rs.getInt("quiz_id"),
                        rs.getInt("points"),
                        rs.getDouble("time_taken")
                    ));
                }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return scoreList;
    }


    /**
     * takes in no parameters and returns a list of all Scores in the database
     */
    public List<Scores> getAllScores() {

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

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return scoreList;
    }
    
}
