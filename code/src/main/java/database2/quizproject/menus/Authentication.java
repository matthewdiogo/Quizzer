package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.UUID;

import database2.quizproject.classes.User;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class for app to manage sign up and log in menus
 * @author: Matthew Maldari
 */

public class Authentication {

    // Sign Up
    public static void signUp(Scanner reader, UsersDAO dao) throws SQLException {

        // ask user
        ColorCodes.clearScreen();
        String username = InputHandling.stringVerify(reader, "Enter a username:");
        

        // checkUsername not in use
        while (dao.usernameExist(username)) {
            ColorCodes.clearScreen();
            String message = ColorCodes.colorString("Username already in use! Try another: ", ColorCodes.RED);
            username = InputHandling.stringVerify(reader, message);
        }

        // passwords, and check match
        ColorCodes.clearScreen();
        String passFirst = InputHandling.passVerify(reader, "Enter a password: (must have at least 1 number, 1 uppercase, 1 lowercase, and 3 characters)");
        ColorCodes.clearScreen();
        String passConfirm = InputHandling.readPassword(reader, "Confirm password:");
        while (!(passFirst.equals(passConfirm))) {
            ColorCodes.clearScreen();
            String message = ColorCodes.colorString("Passwords don't match, enter a new password: (must have at least 1 number, 1 uppercase, 1 lowercase, and 3 characters)", ColorCodes.RED);
            passFirst = InputHandling.passVerify(reader, message);
            ColorCodes.clearScreen();
            passConfirm = InputHandling.readPassword(reader, "Confirm password:");
        }


        // create a user obj with gatherede info
        UUID salt = UUID.randomUUID(); // create a salt
        User newUser = new User(username, passConfirm, false, salt);

        try {
            dao.addUser(newUser);
            ColorCodes.clearScreen();
            String success = "User added successfully! ID: " + newUser.getUserId();
            System.out.println(ColorCodes.colorString(success, ColorCodes.GREEN));

            // if its the first user in the db, set admin to true!
            if (newUser.getUserId() == 1) {
                dao.promote(newUser.getUserId());
                newUser.setAdmin(true);
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Welcome first user! Your admin!", ColorCodes.GREEN));
            }

            // NEW! send them directly to login
            Admin.check(reader, newUser);

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    // Log In
    public static void logIn(Scanner reader, UsersDAO dao) {

        // enter username
        ColorCodes.clearScreen();
        String username = InputHandling.stringVerify(reader, "Enter your username:");

        // enter password
        ColorCodes.clearScreen();
        String pass = InputHandling.readPassword(reader, "Enter your password:");

        try {
            User userAuth = dao.getUserAuth(username, pass);
            if (userAuth == null) {
                // incorrect login
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Error! Username or Password invalid!", ColorCodes.RED));
            } else {
                // Correct login!
                ColorCodes.clearScreen();
                String usernameString = ColorCodes.colorString(userAuth.getUsername(), ColorCodes.BLUE);
                System.out.println("Welcome back: "+usernameString+"\n");

                // send player to checkAdmin Menu
                Admin.check(reader, userAuth);
            }

        } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
        }

    }
    
}
