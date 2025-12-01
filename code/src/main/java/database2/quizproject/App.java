package database2.quizproject;
import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;
import database2.quizproject.menus.Authentication;

/**
 * Main app
 * Starts game from the main menu
 * @author: Matthew Maldari
 */

public class App {

    // fields
    private Scanner reader;
    private DbConnection db;
    private UsersDAO userDao;
    private Authentication authenticator;
    private QuizzesDAO quizDao;
    private QuestionsDAO questionsDao;
    private AnswersDAO aDao;
    private ScoresDAO sDao;

    // constructor
    public App() throws SQLException {
        this.db = new DbConnection();
        this.reader = new Scanner(System.in);
        this.userDao = new UsersDAO(this.db);
        this.quizDao = new QuizzesDAO(this.db);
        this.questionsDao = new QuestionsDAO(this.db);
        this.aDao = new AnswersDAO(this.db);
        this.sDao = new ScoresDAO(db);
        this.authenticator = new Authentication(this.reader, this.userDao, this.quizDao, this.questionsDao, this.aDao, this.sDao);
    }

    // Main
    public static void main( String[] args ) throws SQLException {
        new App().run();
    }

    // run game
    public void run() throws SQLException {
        
        // Game Banner
        ColorCodes.clearScreen();
        System.out.println(ColorCodes.colorString("Welcome to Quizzer!", ColorCodes.BLUE));

        // Start game loop
        boolean mainMenu = true;
        while (mainMenu) {
            
            // Main Menu
            int choice = InputHandling.intRange(this.reader, "\n1. 📝 Sign up\n2. 🔐 Login\n3. ❌ Exit", 1, 3);
            // Sign up
            if (choice == 1) {
                ColorCodes.clearScreen();
                this.authenticator.signUp();
            // Login
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                 this.authenticator.logIn();
            }
            // Exit
            else if (choice == 3) {
                System.out.println(ColorCodes.CLEAR_SCREEN);
	            System.out.println(ColorCodes.colorString("Thanks for playing...", ColorCodes.RED));
                mainMenu = false;
            }
        }

    }

}