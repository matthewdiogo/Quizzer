package database2.quizproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database2.quizproject.classes.Questions;
import database2.quizproject.classes.Quizzes;
import database2.quizproject.util.DbConnection;

public class QuizzesDAO {

    // database connect
    private DbConnection db;
    public QuizzesDAO(DbConnection db) {
        this.db = db;
    }

    
    /**
     * takes in a Quizzes object and adds it to the database
     * method @returns void
     */
    public void addQuiz(Quizzes quiz) {

        // validation, should probably add more later
        if (quiz == null) {
            throw new IllegalArgumentException("quiz cant be null.");
        }

        // query
        String sql = "INSERT INTO quizzes (title, created_by) VALUES (?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, quiz.getTitle());
                ps.setInt(2, quiz.getCreatedBy());
                ps.executeUpdate();

                // store id
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    quiz.setQuizId(rs.getInt(1));
                }
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    
    }

    /**
     * takes in a quiz id and checks if it exists in the database
     * method @returns booelean
     */
    public boolean quizIDExists(int id) {

        // validation
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid quiz id. Must be 1 and up");
        }

        String sql = "SELECT 1 FROM quizzes WHERE quiz_id = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
            ) {

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                return rs.next();
            }

        catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    /**
     * takes in a quizId and userId and deletes the quiz from the database
     * method @returns boolean, true if deleted, false if not
     */
    public boolean deleteQuiz(int quizId, int userId) {

        // validation
        if (quizId <= 0) {
            throw new IllegalArgumentException("Invalid quiz id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM quizzes WHERE quiz_id = ? AND created_by = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quizId);
            ps.setInt(2, userId);

            // if its the user logged that deleted corrctly
            int executed = ps.executeUpdate();
            return executed > 0;


        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }


    /**
     * takes in a userId and returns a list of Quizzes created by that user
     */
    public List<Quizzes> getQuizzesByUser(int user) {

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

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return quizlist;
    }

    
    /**
     * takes in no parameters and returns a list of all Quizzes in the database
     */
    public List<Quizzes> getAllQuizzess() {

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

        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return quizlist;
    }


    /**
     * takes in a quizId and checks if it has questions associated with it
     * method @returns boolean
     */
    public boolean quizHasQuestions(int quizId) {
        
        String sql = "SELECT COUNT(*) FROM quiz_questions WHERE quiz_id = ?";
        try (Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
            
        }

        catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /**
     * takes in a quizId and returns a list of Questions associated with that quiz
     */
    public List<Questions> getQuestionsInQuiz(int quizId) {

    String sql = """

                SELECT q.question_id, q.question_text, q.question_type, q.created_by
                FROM questions q
                JOIN quiz_questions qq ON q.question_id = qq.question_id
                WHERE qq.quiz_id = ?
                                    
                """;
                
    List<Questions> list = new ArrayList<>();
    try (Connection conn = db.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, quizId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Questions(
                rs.getInt("question_id"),
                rs.getString("question_text"),
                rs.getString("question_type"),
                rs.getInt("created_by")
            ));
        }
    }

    catch (SQLException e) {
        System.out.println(e.getMessage());
    }
    
    return list;
}
    
}



