package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;

public class UserManage {

    // manage user Menu
    public static void manageUserMenu(Scanner reader, User userAuth) throws SQLException {

        DbConnection db = new DbConnection();
        UsersDAO dao = new UsersDAO(db);

        boolean manageUsersMenu = true;

        while (manageUsersMenu) {

            // users menu
            System.out.println("Manage Users:");
            int choice = InputHandling.intRange(reader, "\n1. List all users\n2. Promote a user\n3. Delete a user\n4. Go back.", 1, 4);
            
            // List all users
            if (choice == 1) {
                List<User> list = dao.getAllUsers();
                for (User u : list) {
                    System.out.println("ID: " + u.getUserId() + ": Username: " + u.getUsername() + ", isAdmin: " + u.isAdmin());
                }

            // Promote a user
            } else if (choice == 2) {

                if (dao.totalUserNum() == 1) {
                    System.out.println("Your the only user. Sorry.");
                } else {

                    int action = InputHandling.intVerify(reader, "Enter the User ID of the user you want to promote: ");
                    if (action == userAuth.getUserId()) {
                        System.out.println("You cant promote yourself dummy! Your already admin!");
                    }
                    else if (!dao.userIDExists(action)) {
                        System.out.println("User id doesnt not exist.");
                        
                    } else {
                        dao.promote(action);
                        System.out.println("You have succesfully deleted user with id: "+action); // maybe add a get username by id

                    }
                }

            }

            // Delete a user
            else if (choice == 3) {
                
                // go back if only user in db
                if (dao.totalUserNum() == 1) {
                    System.out.println("Your the only user in the db. Sorry.");
                } else {
                    // else ask
                    int action = InputHandling.intVerify(reader, "Enter the User ID of the user you want to delete: ");

                    // cant delete yourself
                    if (action == userAuth.getUserId()) {
                        System.out.println("You cant delete yourself dummy!");
                    } 
                    else if (!dao.userIDExists(action)) {
                        System.out.println("User id doesnt not exist.");
                        
                    } else {
                        dao.deleteUser(action);
                        System.out.println("You have succesfully deleted user with id: "+action); // maybe add a get username by id

                    }
                }
            }
               
            // Go back to previous menu
            else if (choice == 4) {
                System.out.println("Leaving admin menu...");
                break;
            }
        }


    }
    
}
