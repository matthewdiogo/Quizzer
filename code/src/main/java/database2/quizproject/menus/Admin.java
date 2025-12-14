package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class to manage admin menu
 * @author: Matthew Maldari
 */

public class Admin {

    // fields
    private Scanner reader;
    private User userAuth;
    private UsersDAO usersDao;
    private QuizzesDAO quizDao;
    private QuestionManager questionManager;
    private QuestionCreator questionCreator;
    private ScoresDAO sDao;
    private AnswersDAO aDao;

    // constructor
    public Admin(Scanner reader, User userAuth, UsersDAO usersDao, QuizzesDAO quizDao, QuestionsDAO questionsDao, AnswersDAO aDao, ScoresDAO sDao) throws SQLException {
        this.reader = reader;
        this.userAuth = userAuth;
        this.usersDao = usersDao;
        this.quizDao = quizDao;
        this.aDao = aDao;
        this.sDao = sDao;
        this.questionManager = new QuestionManager(questionsDao, quizDao, this.reader, this.userAuth);
        this.questionCreator = new QuestionCreator(questionsDao, aDao, questionManager, this.reader, this.userAuth);
    }

    // method will send user to the correct menu select either admin or player
    public void check() throws SQLException {
        
        if (this.userAuth.isAdmin()) {
               adminSelect(); // go to admin menu

        } else {
            Player player = new Player(reader, userAuth, quizDao, sDao, usersDao, aDao);
            player.menu();
        }
    }

    // admin select (go to player or admin menu)
    public void adminSelect() throws SQLException {

        // loop
        boolean adminSelect = true;
        while (adminSelect) {

            // Main Menu (SignUp/Login)
            System.out.println(ColorCodes.colorString("Admin Select:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 🕹️  Player Menu\n2. 📋 Admin Menu\n3. ↩️  Log out", 1, 3);

            // Go to player game
            if (choice == 1) {
                ColorCodes.clearScreen();
                Player player = new Player(reader, userAuth, quizDao, sDao, usersDao, aDao);
                player.menu();
                
            // Go to admin menu
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                adminMenu();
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
    public void adminMenu() throws SQLException {

        boolean adminMenu = true;
        while (adminMenu) {

            // Welcome to admin menu
            System.out.println(ColorCodes.colorString("Admin Menu:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 👥 Manage Users\n2. 📚 Manage Quizzes\n3. ❓ Manage Questions\n4. ⬅️  Go back", 1, 4);
            
            // Manage users
            if (choice == 1) {
                ColorCodes.clearScreen();
                UserManager manager = new UserManager(this.usersDao, this.reader, this.userAuth);
                manager.menu();

            // Manage Quizzes or view my quizzes
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                QuizManager manager = new QuizManager(this.quizDao, this.reader, this.userAuth);
                manager.menu();
                
            }
            // Go back
            else if (choice == 3) {
                ColorCodes.clearScreen();
                questionCreator.menu();
            }

            // Go back
            else if (choice == 4) {
                ColorCodes.clearScreen();
                adminMenu = false;
            }
        }

    }
    
}