package database2.quizproject.classes;

public class User {
    
    // fields
    private int userId;
    private String username;
    private String password;
    private boolean isAdmin;

    // constructors
    // public User() {}
    // for account creation
    public User(String username, String password, boolean isAdmin) {
        this.username = username;
        this.password = password;
        this.isAdmin = isAdmin;
    }
    // for account authentication
    public User(int userId, String username, String password, boolean isAdmin) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.isAdmin = isAdmin;
    }


    // Getters and Setters methods for all fields

    // user
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    // username
    public String getUsername() {
        return username; 
    }
    public void setUsername(String username) {
        this.username = username;
    }

    // password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // isAdmin
    public boolean isAdmin() {
        return isAdmin;
    }
    public void setAdmin(boolean admin) {
        this.isAdmin = admin;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ userId: "+userId+", username: "+username+", isAdmin: " +isAdmin+"}";
        // no need to print password right?
        return s;
    }
    
}
