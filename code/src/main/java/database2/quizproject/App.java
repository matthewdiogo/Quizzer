package database2.quizproject;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import database2.quizproject.classes.Scores;
import database2.quizproject.classes.User;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.menus.AdminMenu;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;
import database2.quizproject.menus.Authentication;


public class App {

    // Main
    public static void main( String[] args ) throws SQLException {

        // setup
        Scanner reader = new Scanner(System.in);
        DbConnection db = new DbConnection();
        UsersDAO userDao = new UsersDAO(db);
        ScoresDAO scoresDao = new ScoresDAO(db);

        // game banner (tbd)
        System.out.println("Hi welcome to quizzer!");

        // Start game loop
        boolean mainMenu = true;
        while (mainMenu) {
            // Main Menu
            int choice = InputHandling.intRange(reader, "\n1. Sign up\n2. Login\n3. Exit", 1, 3);
            // Sign up
            if (choice == 1) {
                Authentication.signUp(reader, userDao);
            // Login
            } else if (choice == 2) {
                Authentication.logIn(reader, userDao);
            }
            // Exit
            else if (choice == 3) {
                System.out.println("Leaving...");
                break;
            }
        }

    }
    




}