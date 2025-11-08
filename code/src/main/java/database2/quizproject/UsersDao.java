package database2.quizproject;
import java.io.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;
import org.postgresql.ds.PGSimpleDataSource;
import java.io.FileInputStream;
import java.io.IOException;
import javax.sql.DataSource;

public class UsersDao {
    
    // database connect
    private DbConnection db;
    public UsersDao(DbConnection db) {
        this.db = db;
    }

    // Create user
    public void addUser(User user) throws SQLException {

        // validation
        if (user == null) {
            throw new IllegalArgumentException("User cant be null.");
        }
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Needs to be a valid username.");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Needs to be a valid password.");
        }

        // query
        String sql = "INSERT INTO users (username, password, is_admin) VALUES (?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setBoolean(3, user.isAdmin());
                ps.executeUpdate();
        }
    }

    // Delete user
    public void deleteUser(int userId) throws SQLException {

        // validation
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user id. Must be 1 and up");
        }

        // query
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        }
    }

    // Find user
    public List<User> findUser(String find) throws SQLException {

        if (find == null || find.trim().isEmpty()) {
            throw new IllegalArgumentException("Search cant be empty!");
        }

        List<User> results = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE username ILIKE ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + find + "%");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    results.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getBoolean("is_admin")
                    ));
                }
            }

        return results;
    }

    // List all users
    public List<User> getAllUsers() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY user_id";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    users.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getBoolean("is_admin")
                    ));
                }
            }

        return users;
    }

}