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

    /**
     * takes in a User object and adds it to the database
     */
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
        // added hash in creation
        // added salt

        String sql = """
                
        INSERT INTO users (
            username,
            password,
            salt,
            is_admin
        )
        VALUES (
            ?,
            ENCODE(SHA256(?::text::bytea || ?::text::bytea), 'hex'),
            ?,
            ?)
                
        """;

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setObject(3, user.getSalt()); // made object for uuid
                ps.setObject(4, user.getSalt()); // made object for uuid
                ps.setBoolean(5, user.isAdmin());
                ps.executeUpdate();

                // for generated keys
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int genID = rs.getInt(1); // gets the data from the first column, i.e., the id
                    user.setUserId(genID);
                } // so using generated keys, we can now properly display the generated user id
        }
    }

    /**
     * takes in a userId and deletes that user from the database
     */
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

    
    /**
     * takes in a username and checks if it exists in the database
     * method @returns booelean
     */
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

    /**
     * takes in a userId and checks if it exists in the database
     * method @returns booelean
     */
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

    /**
     * takes in no parameters and returns a list of all Users in the database
     */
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
                        rs.getBoolean("is_admin"),
                        rs.getObject("salt", java.util.UUID.class)
                    ));
                }
            }

        return users;
    }

    
    /**
     * takes in no parameters and returns the total number of users in the database
     */
    public int totalUserNum() throws SQLException {
         return getAllUsers().size();
    }


    /**
     * takes in a userId and returns the username associated with that id
     */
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

    

    /**
     * takes in a username and password and returns the User object if found
     */
    // updated hash
    public User getUserAuth(String username, String password) throws SQLException {
        
        String sql = """

        SELECT user_id, username, password, salt, is_admin
        FROM users
        WHERE username = ?
        AND ENCODE(SHA256((? || salt)::bytea), 'hex') = password;

        """;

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
                    rs.getBoolean("is_admin"),
                    rs.getObject("salt",java.util.UUID.class) // need to import UUID
                );  
            
            } else {
                return null;
            }


        }
    }

    /**
     * takes in a userId and promotes that user to admin
     */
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



    /**
     * takes in a userId and checks if the user is an admin
     * method @returns boolean
     */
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