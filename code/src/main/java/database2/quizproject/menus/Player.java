package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Options;
import database2.quizproject.classes.Questions;
import database2.quizproject.classes.Quizzes;
import database2.quizproject.classes.Scores;
import database2.quizproject.classes.User;
import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.dao.ScoresDAO;
import database2.quizproject.dao.UsersDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;


public class Player {

    private Scanner reader;
    private UsersDAO usersDao;
    private QuizzesDAO quizDao;
    private AnswersDAO aDao;
    private User userAuth;
    // fields for player
    private ScoresDAO scoresDao;
    // constructor
    public Player(Scanner reader, User userAuth,QuizzesDAO quizDao, ScoresDAO scoresDao, UsersDAO usersDao, AnswersDAO aDao) {
        this.reader = reader;
        this.userAuth = userAuth;
        this.quizDao = quizDao;
        this.scoresDao = scoresDao;
        this.usersDao = usersDao;
        this.aDao = aDao;
    }

    public void menu() throws SQLException {

        boolean playerMenu = true;

        while (playerMenu) {

            // Welcome to player menu
            System.out.println(ColorCodes.colorString("Player Menu:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 🎮 Play a Quiz!\n2. 📊 View My Scores\n3. 🏆 View Leaderboards for a quiz\n4. ↩️  Logout", 1, 4);
            
            // Play Quiz
            if (choice == 1) {
                ColorCodes.clearScreen();
                playQuiz();

            // View all My scores
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                myScores();

                
            }
            // View Leaderboards (top 3) for a specific quiz
            else if (choice == 3) {
                ColorCodes.clearScreen();
                top3();
            }

            // Go back
            else if (choice == 4) {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("You have logged out.", ColorCodes.YELLOW));
                playerMenu = false;
            }
        }
    }


    public void top3() throws SQLException {

        // if empty
        List<Quizzes> allQuizzes = this.quizDao.getAllQuizzess();
        if (allQuizzes.isEmpty()) {
            System.out.println(ColorCodes.colorString("There are no quizzes yet. Please come back later.", ColorCodes.YELLOW));
        } else {
            
            // Print quiz menu
            String quizMenu = "Select a quiz to view it's leaderboard:\n";
            for (int i = 0; i < allQuizzes.size(); i++) {
                Quizzes q = allQuizzes.get(i);
                quizMenu += (i + 1) + ") " + q.getTitle() + "\n";
            }

            // get the quiz id
            int quizChoice = InputHandling.intRange(this.reader, quizMenu, 1, allQuizzes.size());
            Quizzes chosenQuiz = allQuizzes.get(quizChoice - 1);
            int quizId = chosenQuiz.getQuizId();

            // print the top 3
            List<Scores> top3 = this.scoresDao.getTop3(quizId);
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("Leaderboard for: ", ColorCodes.BLUE) + chosenQuiz.getTitle());
            if (top3.isEmpty()) {
                System.out.println("No scores yet for this quiz!");
            } else {
                for (int i = 0; i < top3.size(); i++) {
                    Scores s = top3.get(i);
                    String username = this.usersDao.getUsernameById(s.getUserId());
                    System.out.println(
                        (i+1)+") " + username +
                                " | Points: " + s.getPoints() +
                                " | Time: " + s.getTime() + "s");
                }
                System.out.println("");
            }

        }

    }

    // show my scores
    public void myScores() throws SQLException {

        // fetch all quizzes and map ids to titles, NEW! using hash map as seen recently in our java project 
        List<Quizzes> allQuizzes = this.quizDao.getAllQuizzess();
        HashMap<Integer, String> quizTitleMap = new HashMap<>();
        for (Quizzes q : allQuizzes) {
            quizTitleMap.put(q.getQuizId(), q.getTitle());
        }   

        // get score list by the user
        List<Scores> myScores = this.scoresDao.getScoresByUser(this.userAuth.getUserId());
        if (myScores.isEmpty()) {
            System.out.println(ColorCodes.colorString("You have no scores recorded yet. Play a quiz to see!", ColorCodes.YELLOW));
        } else {
            System.out.println(ColorCodes.colorString("Your Scores:", ColorCodes.BLUE));
            for (Scores s : myScores) {
                String quizTitle = quizTitleMap.get(s.getQuizId()); // new, get the title with the associated id in hashmap
                // System.out.println("Quiz: "+ s.getQuizId()+", Points:" +s.getPoints()+", Time: "+s.getTime() + "s"); 
                System.out.println(quizTitle+" | Points: " +s.getPoints()+" | Time: "+s.getTime() + "s"); 
            }
            System.out.println("");
        }

    }

    // play quiz game
    public void playQuiz() throws SQLException {
        
        // get only quizzes with at least one question
        List<Quizzes> nonEmpty = new ArrayList<>();
        List<Quizzes> quizList = this.quizDao.getAllQuizzess();
        for (Quizzes q : quizList) {
            if (this.quizDao.quizHasQuestions(q.getQuizId())) {
                nonEmpty.add(q);
            }
        }

        // make sure the user has at least 1 quiz and 1 question
        if (nonEmpty.size() == 0){
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no quizzes to play!, Please check back later...", ColorCodes.YELLOW));
        // if then, ask them to add quiestions to quizzes    
        } else {

                // Print quizzes
                ColorCodes.clearScreen();
                String quizMenu = "Available Quizzes:\n";
                for (int i = 0; i < nonEmpty.size(); i++) {
                    Quizzes q = nonEmpty.get(i);
                    quizMenu += (i + 1) + ") " + q.getTitle() + " (ID: " + q.getQuizId() + ")\n";
                }

                // Get user selection
                int quizChoice = InputHandling.intRange(this.reader, quizMenu, 1, nonEmpty.size());
                Quizzes chosenQuiz = nonEmpty.get(quizChoice - 1);
                int quizId = chosenQuiz.getQuizId();
                List<Questions> quizQuestions = this.quizDao.getQuestionsInQuiz(quizId);
                Collections.shuffle(quizQuestions); // added shuffle questions

                // Play the quiz
                int points = 0;
                long startTime = System.currentTimeMillis();
                for (Questions q : quizQuestions) {

                    if (q.getQuestionType().equals("short answer")) {
                        
                        ColorCodes.clearScreen();
                        String attempt = InputHandling.stringVerify(this.reader, q.getQuestionText());
                        if (this.aDao.isShortCorrect(q.getQuestionId(), attempt)) {
                            points++;
                        }

                    }
                     else if(q.getQuestionType().equals("multiple")) {

                        // print options
                        ColorCodes.clearScreen();
                        String prompt = q.getQuestionText() + "\n\n";
                        List<Options> options = this.aDao.getOptionsByQuestion(q.getQuestionId());
                        for (int i = 0; i < options.size(); i++) {
                            prompt += (i + 1) + ") " + options.get(i).getOptionText() + "\n";
                        }
                        prompt += "\nSelect your answer:\n";

                        int choice = InputHandling.intRange(this.reader, prompt, 1, options.size());
                        int selected = options.get(choice - 1).getOptionId();
                        if (this.aDao.isMultipleCorrect(q.getQuestionId(), selected)) {
                            points++;
                        }

                    } else {
                        // debugging
                        System.out.println("ERROR: bug in question type");
                    }

                }
                // long end time
                long endTime = System.currentTimeMillis();
                double time = (endTime - startTime) / 1000.0; // convert to seconds

                // show player score
                this.scoresDao.addScore(this.userAuth.getUserId(), quizId, points, time);
                ColorCodes.clearScreen();
                String result = "Quiz complete! Your score: " + points + "/" + quizQuestions.size();
                System.out.println(ColorCodes.colorString(result, ColorCodes.GREEN));
                System.out.println("");
                
        }
     
    
    
    }

   
    
}
