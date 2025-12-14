package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;


/**
 * Helper class to manage users menu
 * @author: Matthew Maldari
 */

public class UserManager {

    // fields
    private UsersDAO usersDao;
    private Scanner reader;
    private User userAuth;

    // constructor
    public UserManager(UsersDAO usersDao, Scanner reader, User userAuth) {
        this.usersDao = usersDao;
        this.reader = reader;
        this.userAuth = userAuth;
    }

    // manage user Menu
    public void menu() throws SQLException {

        // users menu loop
        boolean manageUsersMenu = true;
        while (manageUsersMenu) {

            // users menu
            System.out.println(ColorCodes.colorString("Users settings:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 👥 List all users\n2. ⭐ Promote a user\n3. 🗑️  Delete a user\n4. ⬅️  Go back", 1, 4);
            
            // List all users
            if (choice == 1) {
                ColorCodes.clearScreen();
                List<User> list = this.usersDao.getAllUsers();

                // if your the only user
                if (list.size() == 1) {
                    System.out.println(ColorCodes.colorString("Your the only user.", ColorCodes.RED));

                } else {
                    // else lists all the users
                    System.out.println(ColorCodes.colorString("Here are all the users:", ColorCodes.BLUE));
                    for (User u : list) {
                        System.out.println("ID: " + u.getUserId() + ": Username: " + u.getUsername() + ", isAdmin: " + u.isAdmin());
                    }
                    System.out.println("");
                }


            // Promote a user
            } else if (choice == 2) {
                ColorCodes.clearScreen();

                // doesnt work if your the only user
                if (this.usersDao.totalUserNum() == 1) {
                    ColorCodes.clearScreen();
                    System.out.println(ColorCodes.colorString("Your the only user. Sorry.", ColorCodes.YELLOW));
                } else {

                    // enter userid to promote
                    int action = InputHandling.intVerify(this.reader, "Enter the User ID of the user you want to promote: ");
                    if (action == this.userAuth.getUserId()) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("You can't promote yourself dummy! Your already admin!", ColorCodes.YELLOW));
                    }

                    // user id doesnt exist
                    else if (!this.usersDao.userIDExists(action)) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("User id does not exist.", ColorCodes.YELLOW));
                        
                    // user already promoteed   
                    }  else if (this.usersDao.isAlreadyAdmin(action)) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("User is already admin.", ColorCodes.YELLOW));
                        
                    // else promotes user    
                    }else {
                        this.usersDao.promote(action);
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("You have succesfully promoted user with id: "+action, ColorCodes.GREEN));
                        

                    }
                }

            }

            // Delete a user
            else if (choice == 3) {
                ColorCodes.clearScreen();
                
                // go back if only user in db
                if (this.usersDao.totalUserNum() == 1) {
                    ColorCodes.clearScreen();
                    System.out.println(ColorCodes.colorString("Your the only user in the db. Sorry.", ColorCodes.RED));
                } else {
                    // else ask
                    int action = InputHandling.intVerify(this.reader, "Enter the User ID of the user you want to delete: ");

                    // cant delete yourself
                    if (action == this.userAuth.getUserId()) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("ERROR: You cant delete yourself dummy!", ColorCodes.RED));
                    } 
                    // user id no bueno
                    else if (!this.usersDao.userIDExists(action)) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("ERROR: User id doesnt not exist.", ColorCodes.RED));
                    
                    // else adds user
                    } else {
                        this.usersDao.deleteUser(action);
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("You have succesfully deleted user with id: "+action, ColorCodes.GREEN));

                    }
                }
            }
               
            // Go back to previous menu
            else if (choice == 4) {
                ColorCodes.clearScreen();
                break;
            }
        }


    }
    
}