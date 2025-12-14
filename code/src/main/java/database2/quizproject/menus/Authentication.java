package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.UUID;

import database2.quizproject.classes.User;
import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class for app to manage sign up and log in menus
 * @author: Matthew Maldari
 */

public class Authentication {

    // setup fields 
    private Scanner reader;
    private UsersDAO usersDao;
    private QuizzesDAO quizDao;
    private QuestionsDAO questionsDao;
    private AnswersDAO aDao;
    private ScoresDAO sDao;

    // constructor
    public Authentication(Scanner reader, UsersDAO userDao, QuizzesDAO quizDao, QuestionsDAO questionsDao, AnswersDAO aDao, ScoresDAO sDao) {
        this.reader = reader;
        this.usersDao = userDao;
        this.quizDao = quizDao;
        this.questionsDao = questionsDao;
        this.aDao = aDao;
        this.sDao = sDao;
    }

    // Sign Up
    public void signUp() throws SQLException {

        // ask user
        ColorCodes.clearScreen();
        String username = InputHandling.stringVerify(this.reader, "Enter a username:");
        

        // checkUsername not in use
        while (this.usersDao.usernameExist(username)) {
            ColorCodes.clearScreen();
            String message = ColorCodes.colorString("Username already in use! Try another: ", ColorCodes.RED);
            username = InputHandling.stringVerify(this.reader, message);
        }

        // passwords, and check match
        ColorCodes.clearScreen();
        String passFirst = InputHandling.passVerify(this.reader, "Enter a password: (must have at least 1 number, 1 uppercase, 1 lowercase, and 3 characters)");
        ColorCodes.clearScreen();
        String passConfirm = InputHandling.readPassword(this.reader, "Confirm password:");
        while (!(passFirst.equals(passConfirm))) {
            ColorCodes.clearScreen();
            String message = ColorCodes.colorString("Passwords don't match, enter a new password: (must have at least 1 number, 1 uppercase, 1 lowercase, and 3 characters)", ColorCodes.RED);
            passFirst = InputHandling.passVerify(this.reader, message);
            ColorCodes.clearScreen();
            passConfirm = InputHandling.readPassword(this.reader, "Confirm password:");
        }


        // create a user obj with gatherede info
        UUID salt = UUID.randomUUID(); // create a salt
        User newUser = new User(username, passConfirm, false, salt);

        try {
            this.usersDao.addUser(newUser);
            ColorCodes.clearScreen();
            String success = "User added successfully! ID: " + newUser.getUserId();
            System.out.println(ColorCodes.colorString(success, ColorCodes.GREEN));

            // if its the first user in the db, set admin to true!
            if (newUser.getUserId() == 1) {
                this.usersDao.promote(newUser.getUserId());
                newUser.setAdmin(true);
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Welcome first user! Your admin!", ColorCodes.GREEN));
            }

            // NEW! send them directly to login
            Admin adminHandler = new Admin(this.reader, newUser, this.usersDao, this.quizDao, this.questionsDao, this.aDao, this.sDao);
            adminHandler.check();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    // Log In
    public void logIn() {

        // enter username
        ColorCodes.clearScreen();
        String username = InputHandling.stringVerify(this.reader, "Enter your username:");

        // enter password
        ColorCodes.clearScreen();
        String pass = InputHandling.readPassword(this.reader, "Enter your password:");

        try {
            User userAuth = this.usersDao.getUserAuth(username, pass);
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
                Admin adminHandler = new Admin(this.reader, userAuth, this.usersDao, this.quizDao, this.questionsDao, this.aDao, this.sDao);
                adminHandler.check();
            }

        } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
        }

    }
    
}