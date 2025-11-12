package database2.quizproject;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


public class App {
    // Main
    public static void main( String[] args ) throws SQLException {

        // setup
        Scanner reader = new Scanner(System.in);
        DbConnection db = new DbConnection();
        UsersDAO userDao = new UsersDAO(db);
        ScoresDAO scoresDao = new ScoresDAO(db);


        // add also db conffig? optional?
        // add quiz game banner
        // small commit each time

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
                    // inconrrect login
                    System.out.println("Error! Username or Password invalid!");
                } else {
                    // Correct login!
                    System.out.println("Login succesful! Welcome back :"+userAuth.getUsername());

                    // play loop
                    boolean loggedIn = true;
                    checkAdmin(userAuth, loggedIn);
                    


                }

            } catch (SQLException e) {
                 System.out.println("Error during login: " + e.getMessage());
            }
    
        } else {
            System.out.println("Invalid option");
        }

        // reader.close(); ????? error

        



     


        
    }






    // game method for admin select
    public static void checkAdmin(User userAuth, boolean loggedIn) throws SQLException {

        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);

        if (userAuth.isAdmin() == true) {
                int adminChoice = adminSelect();
        } else {
                playerGame(userAuth, loggedIn); // get too player game
                // need to go back to maine menu!!!!!!!!!!

        } // add exceptions and loops, and input exception
    
        
    }

        // game method for player menu
    public static void playerGame(User userAuth, boolean loggedIn) throws SQLException {

        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);

        while (loggedIn) {

            int playChoice = playerMenu();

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

    // game method for player menu
    public static void adminGame(User userAuth, boolean loggedIn) throws SQLException {

        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);

        while (loggedIn) {

            int playChoice = playerMenu();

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

    public static int playerMenu() {

        Scanner reader = new Scanner(System.in);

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

    public static int adminSelect() {

        Scanner reader = new Scanner(System.in);

        System.out.println("1. Player Menu");
        System.out.println("2. Admin Menu");
        System.out.println("");
        System.out.println("Enter your option:");

        int choice = reader.nextInt();
        reader.nextLine();
        return choice;

    }

    public static int adminMenu() {

        Scanner reader = new Scanner(System.in);

        System.out.println("Player Menu:");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Quizzes");
        System.out.println("3. View My Quizzes");
        System.out.println("4. Logout");
        System.out.println("");
        System.out.println("Enter your option:");

        int choice = reader.nextInt();
        reader.nextLine();
        return choice;

    }



}
