package database2.quizproject;
import java.sql.SQLException;
import java.util.Scanner;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;
import database2.quizproject.menus.Authentication;


public class App {

    // Main
    public static void main( String[] args ) throws SQLException {

        // clear terminal text
        ColorCodes.clearScreen();

        // setup
        Scanner reader = new Scanner(System.in);
        DbConnection db = new DbConnection();
        UsersDAO userDao = new UsersDAO(db);

        // game banner (tbd)
        System.out.println("Hi welcome to quizzer!");

        // Start game loop
        boolean mainMenu = true;
        while (mainMenu) {
            // Main Menu
            int choice = InputHandling.intRange(reader, "\n1. Sign up\n2. Login\n3. Exit", 1, 3);
            // Sign up
            if (choice == 1) {
                ColorCodes.clearScreen();
                Authentication.signUp(reader, userDao);
            // Login
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                Authentication.logIn(reader, userDao);
            }
            // Exit
            else if (choice == 3) {
                ColorCodes.clearScreen();
                System.out.println("Quitting...");
                break;
            }
        }

    }
    




}