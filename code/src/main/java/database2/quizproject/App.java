package database2.quizproject;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


public class App {


    /*
     * Creating a new user account.
     * Login with a user account.
     * As an admin:
        * Create questions with a different number of options. Be prepared to show creating questions with 2 or more options. There should be no limit.
        * Creating quizzes with a different number of questions. Be prepared to show quizzes with many questions added. There should be no limit.
        * List all users.
        * Make a user an admin.
        * Delete a user.
     * As a player:        
        * List quizzes that are available to play.
        * Playing a quiz.
        * Viewing the score of quizzes taken by the player.
        * Viewing the leaderboard for a specific quiz.
        * Show multiple players.
        * Show ranking when 2 or more players have the same score different completion times.
     */

    // Main
    public static void main( String[] args ) throws SQLException {

        // setup
        Scanner reader = new Scanner(System.in);
        DbConnection db = new DbConnection();
        UsersDAO userDao = new UsersDAO(db);
        ScoresDAO scoresDao = new ScoresDAO(db);


        // add also db conffig? optional?
        // add quiz game banner

        System.out.println("Hi welcome to quizzer!");
        System.out.println("");
        // add exception handling
        System.out.println("1. Sign up");
        System.out.println("2. Login");


        int option = reader.nextInt();
        reader.nextLine();

        if (option == 1) {

            System.out.println("Enter a username");
            String username = reader.nextLine().trim(); // .trim good to remove empty spcaes between ????


            System.out.println("Enter a password:");
            char pw[] = System.console().readPassword(); // used via doc
            String pass = new String(pw);
            // ask password confrim when signing up?


            User newUser = new User(username, pass, false);

            try {
                userDao.addUser(newUser);
                System.out.println("User added successfully! ID: " + newUser.getUserId());
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }


        } else if (option == 2) {

            System.out.println("Enter a username");
            String username = reader.nextLine();

            System.out.println("Enter a password");
            String pass = reader.nextLine();


            try {

                User userAuth = userDao.getUserAuth(username, pass);
                if (userAuth == null) {
                    System.out.println("Error! Username or Password invalid!");
                } else {
                    System.out.println("Login succesful! Welcome back :"+userAuth.getUsername());

                    // play loop
                    boolean loggedIn = true;
                    while (loggedIn) {
                        playMenu();
                        int playChoice = reader.nextInt();
                        reader.nextLine();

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

            } catch (SQLException e) {
                 System.out.println("Error during login: " + e.getMessage());
            }
    
        } else {
            System.out.println("Invalid option");
        }

        // reader.close(); ????? error

        



     


        
    }

    public static void playMenu() {

        System.out.println("Player Menu:");
        System.out.println("1. Take Quiz");
        System.out.println("2. View My Scores");
        System.out.println("3. View Leaderboards (top 3)");
        System.out.println("4. Logout");
        System.out.println("");
        System.out.println("Enter your option:");

    }



}
