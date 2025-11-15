package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;

public class AdminMenu {

    // will send user to the correct menu select either admin options
    public static void checkAdmin(Scanner reader, User userAuth) throws SQLException {

        // DbConnection db = new DbConnection();

        if (userAuth.isAdmin() == true) {
               adminSelect(reader, userAuth);

        } else {
            // playerGame(reader, userAuth); // get to player game
        }
    }

    public static void adminSelect(Scanner reader, User userAuth) throws SQLException {

        reader = new Scanner(System.in);


        boolean adminSelect = true;
        while (adminSelect) {

            // Main Menu (SignUp/Login) 
            int choice = InputHandling.intRange(reader, "\n1. Player Menu\n2. Admin Menu\n3. Log out", 1, 3);

            // Go to player game
            if (choice == 1) {
                // goes to player game, not yet implemented
            // Go to admin menu
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                adminMenu(reader, userAuth);
            }
            // Exit
            else if (choice == 3) {
                ColorCodes.clearScreen();
                System.out.println("Logging out...");
                break;
            }
        }
    }

    public static void adminMenu(Scanner reader, User userAuth) throws SQLException {

        reader = new Scanner(System.in);

        boolean adminMenu = true;
        while (adminMenu) {

            // Welcome to admin menu
            System.out.println("Admin Menu:");
            int choice = InputHandling.intRange(reader, "\n1. Manage Users\n2. Manage Quizzes\n3. Go back", 1, 3);
            
            // Manage users
            if (choice == 1) {
                ColorCodes.clearScreen();
                UserManager.menu(reader, userAuth);

            // Manage Quizzes or view my quizzes
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                QuizManager.menu(reader, userAuth);
                
            }
            // Go back
            else if (choice == 3) {
                ColorCodes.clearScreen();
                System.out.println("Leaving admin menu...");
                adminMenu = false;
            }
        }

    }
    
}
