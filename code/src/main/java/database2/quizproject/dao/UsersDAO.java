package database2.quizproject.dao;

import java.sql.*;

import java.util.*;

import database2.quizproject.classes.User;
import database2.quizproject.util.DbConnection;

public class UsersDAO {
    
    // database connect
    private DbConnection db;
    public UsersDAO(DbConnection db) {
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
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setBoolean(3, user.isAdmin());
                ps.executeUpdate();

                // for generated keys
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int genID = rs.getInt(1); // gets the data from the first column, i.e., the id
                    user.setUserId(genID);
                } // so using generated keys, we can now properly display the generated user id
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

    // // Find user
    // public List<User> findUser(String find) throws SQLException {

    //     if (find == null || find.trim().isEmpty()) {
    //         throw new IllegalArgumentException("Search cant be empty!");
    //     }

    //     List<User> results = new ArrayList<>();
    //     String sql = "SELECT * FROM users WHERE username ILIKE ?";

    //     try (
    //         Connection conn = db.getConnection();
    //         PreparedStatement ps = conn.prepareStatement(sql)) {
    //             ps.setString(1, "%" + find + "%");
    //             ResultSet rs = ps.executeQuery();
    //             while (rs.next()) {
    //                 results.add(new User(
    //                     //rs.getInt("user_id"),
    //                     rs.getString("username"),
    //                     rs.getString("password"),
    //                     rs.getBoolean("is_admin")
    //                 ));
    //             }
    //         }

    //     return results;
    // }

    // username exists
    public boolean usernameExist(String username) throws SQLException {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cant be empty!");
        }

        String sql = "SELECT 1 FROM users WHERE username = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
            ) {

                ps.setString(1, username);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    return true; // username exists
                } else {
                    return false; // username available
                } 
                
            }

    }

    public boolean userIDExists(int id) throws SQLException {

        // validation
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid user id. Must be 1 and up");
        }

        String sql = "SELECT 1 FROM users WHERE user_id = ?";

        try (
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
            ) {

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    return true; // userid exists
                } else {
                    return false; // userid available
                } 
                
            }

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

    // number of total users
    public int totalUserNum() throws SQLException {
         return getAllUsers().size();
    }

    public String getUsernameById(int userId) throws SQLException {
        String sql = "SELECT user_id, username, password FROM users WHERE user_id = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
           
            if (rs.next()) {
                return rs.getString("username");
            } else {
                return null; // or throw an exception if preferred
            }
            
        }
    }

    

    // User authentication
    public User getUserAuth(String username, String password) throws SQLException {
        
        String sql = "SELECT user_id, username, password, is_admin FROM users where username = ? AND password = ?";
        try(
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
        
            if (rs.next()) {
                return new User(
                    rs.getInt("user_id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getBoolean("is_admin")
                );  
            
            } else {
                return null;
            }


        }
    }

    // make a user admin
    public void promote(int userId) throws SQLException {

        String sql = "UPDATE users SET is_admin = true WHERE user_id = ?";

        try(
            Connection conn = db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        }
    }



    // is already admin
    public boolean isAlreadyAdmin(int userId) throws SQLException {
    String sql = "SELECT is_admin FROM users WHERE user_id = ?";
    try (Connection conn = db.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        // check
        if (rs.next()) {
            return rs.getBoolean("is_admin"); 
        } else {
            return false; 
        }
        
    }


    }


}