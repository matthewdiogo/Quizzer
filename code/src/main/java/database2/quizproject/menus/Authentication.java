package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

public class Authentication {

    // Sign Up
    public static void signUp(Scanner reader, UsersDAO dao) throws SQLException {

        ColorCodes.clearScreen();

        // ask user
        String username = InputHandling.stringVerify(reader, "Enter a username:");
        ColorCodes.clearScreen();

        // checkUsername not in use
        while (dao.usernameExist(username)) {
            username = InputHandling.stringVerify(reader, "Username already in use! Try another: ");
            ColorCodes.clearScreen();
        }

        // passwords, and check match
        String passFirst = InputHandling.stringVerify(reader, "Enter a password:");
        ColorCodes.clearScreen();
        String passConfirm = InputHandling.stringVerify(reader, "Confirm password:");
        ColorCodes.clearScreen();
        while (!(passFirst.equals(passConfirm))) {
            passFirst = InputHandling.stringVerify(reader, "Passwords don't match, enter a new password:");
            ColorCodes.clearScreen();
            passConfirm = InputHandling.stringVerify(reader, "Confirm password:");
            ColorCodes.clearScreen();
        }

        // create a user obj with gatherede info
        User newUser = new User(username, passConfirm, false);

        try {
            dao.addUser(newUser);
            System.out.println("User added successfully! ID: " + newUser.getUserId());

            // if its the first user in the db, set admin to true!
            if (newUser.getUserId() == 1) {
                dao.promote(newUser.getUserId());
                System.out.println("Welcome first user! Your admin!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    // Log In
    public static void logIn(Scanner reader, UsersDAO dao) {

        ColorCodes.clearScreen();
		

        // enter username
        System.out.println("Enter your username:");
        String username = reader.nextLine().trim();
        ColorCodes.clearScreen();

        // enter & mask password
        System.out.println("Enter your password:");
        char pw[] = System.console().readPassword();
        String pass = new String(pw).trim();
        ColorCodes.clearScreen();

        try {
            User userAuth = dao.getUserAuth(username, pass);
            if (userAuth == null) {
                // incorrect login
                System.out.println("Error! Username or Password invalid!");
            } else {
                // Correct login!
                System.out.println("Login succesful! Welcome back, "+userAuth.getUsername()+".");

                // send player to checkAdmin Menu
                AdminMenu.checkAdmin(reader, userAuth);
            }

        } catch (SQLException e) {
                System.out.println("Error during login: " + e.getMessage());
        }

    }
    
}
