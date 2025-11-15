package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Scores;
import database2.quizproject.classes.User;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.util.DbConnection;

public class PlayerMenu {

    public static void playerGame(Scanner reader, User userAuth) throws SQLException {

        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);
        boolean loggedIn = true;


        while (loggedIn) {

            int playChoice = playerMenu(reader);

            if (playChoice == 1) {
                // add quiz-taking
            } else if (playChoice == 2) {
                List<Scores> scores = scoresDao.getScoresByUser(userAuth.getUserId());
                Scores.printList(scores);
            } else if (playChoice == 3) {
                List<Scores> scores = scoresDao.getTop3();
                Scores.printList(scores);
            } else if (playChoice == 4) {
                System.out.println("Logging out...");
                loggedIn = false; // exit
            } else {
                System.out.println("Invalid choice!, Please try again.");
            } // add exceptions and loops, and input exception
    
        }
    }

    public static int playerMenu(Scanner reader) {

        reader = new Scanner(System.in);

        System.out.println("Player Menu:");
        System.out.println("1. Take Quiz");
        System.out.println("2. View My Scores");
        System.out.println("3. View Leaderboards (top 3)");
        System.out.println("4. Logout");
        System.out.println("");
        System.out.println("Enter your option:");

        int choice = reader.nextInt();
        reader.nextLine();
        return choice;

    }
    
}
