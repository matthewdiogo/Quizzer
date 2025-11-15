package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;

public class AdminMenu {

    // will send user to the correct menu select either admin options or 

    // if the user is admin, 
    public static void checkAdmin(Scanner reader, User userAuth) throws SQLException {

        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);

        if (userAuth.isAdmin() == true) {
               adminSelect(reader, userAuth);

        } else {
                // playerGame(reader, userAuth); // get too player game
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
                adminMenu(reader, userAuth);
            }
            // Exit
            else if (choice == 3) {
                System.out.println("Logging out...");
                break;
            }
        }

    }

    public static void adminMenu(Scanner reader, User userAuth) throws SQLException {

        reader = new Scanner(System.in);

        boolean adminMenu = true;
        while (adminMenu) {

            // Admin menu
            System.out.println("Admin Menu:");
            // int choice = InputHandling.intRange(reader, "\n1. List all users\n2. Promote a user\n3. Delete a user\n4. Create a Question\n5. Create a Quiz\n6. Go back.", 1, 6);
            int choice = InputHandling.intRange(reader, "\n1. Manage Users\n2. Manage Quizzes / View My Quizzes\n3. Go back", 1, 3);
            
            //Manage usersMenu
            if (choice == 1) {
                UserManage.manageUserMenu(reader, userAuth);

            // Manage Quizzes or view my quizzes
            } else if (choice == 2) {
                
            }
            // Go back
            else if (choice == 3) {
                System.out.println("Leaving admin menu...");
                adminMenu = false;
            }
        }

    }
    
}
