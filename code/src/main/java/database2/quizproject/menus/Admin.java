package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class to manage admin menu
 * @author: Matthew Maldari
 */

public class Admin {

    // method will send user to the correct menu select either admin or player
    public static void check(Scanner reader, User userAuth) throws SQLException {
        
        if (userAuth.isAdmin() == true) {
               adminSelect(reader, userAuth); // go to admin menu

        } else {
            Player.playerMenu(reader, userAuth); // get to player game
        }
    }

    // admin select (go to player or admin menu)
    public static void adminSelect(Scanner reader, User userAuth) throws SQLException {

        // loop
        boolean adminSelect = true;
        while (adminSelect) {

            // Main Menu (SignUp/Login)
            System.out.println(ColorCodes.colorString("Admin Select:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(reader, "\n1. 🕹️  Player Menu\n2. 📋 Admin Menu\n3. ↩️  Log out", 1, 3);

            // Go to player game
            if (choice == 1) {
                ColorCodes.clearScreen();
                Player.playerMenu(reader, userAuth); // get to player game
            // Go to admin menu
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                adminMenu(reader, userAuth);
            }
            // Exit
            else if (choice == 3) {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("You have logged out.", ColorCodes.YELLOW));
                adminSelect = false;
            }
        }
    }

    // admin Menu
    public static void adminMenu(Scanner reader, User userAuth) throws SQLException {

        boolean adminMenu = true;
        while (adminMenu) {

            // Welcome to admin menu
            System.out.println(ColorCodes.colorString("Admin Menu:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(reader, "\n1. 👥 Manage Users\n2. 📚 Manage Quizzes\n3. ❓ Manage Questions\n4. ⬅️  Go back", 1, 4);
            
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
                QuestionCreator.menu(reader, userAuth);
            }

            // Go back
            else if (choice == 4) {
                ColorCodes.clearScreen();
                adminMenu = false;
            }
        }

    }
    
}
