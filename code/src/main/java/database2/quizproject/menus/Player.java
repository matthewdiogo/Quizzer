package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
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
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;


public class Player {

    public static void playerMenu(Scanner reader, User userAuth) throws SQLException {

        boolean playerMenu = true;

        while (playerMenu) {

            // Welcome to player menu
            System.out.println(ColorCodes.colorString("Player Menu:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(reader, "\n1. 🎮 Play a Quiz!\n2. 📊 View My Scores\n3. 🏆 View Leaderboards for a quiz\n4. ↩️  Logout", 1, 4);
            
            // Play Quiz
            if (choice == 1) {
                ColorCodes.clearScreen();
                playQuiz(reader, userAuth);

            // View all My scores
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                myScores(reader, userAuth);

                
            }
            // View Leaderboards (top 3) for a specific quiz
            else if (choice == 3) {
                ColorCodes.clearScreen();
                top3(reader, userAuth);
            }

            // Go back
            else if (choice == 4) {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("You have logged out.", ColorCodes.YELLOW));
                playerMenu = false;
            }
        }
    }


    public static void top3(Scanner reader, User userAuth) throws SQLException {

        // setup
        DbConnection db = new DbConnection();
        // QuestionsDAO qDao = new QuestionsDAO(db);
        QuizzesDAO quizDao = new QuizzesDAO(db);
        ScoresDAO scoresDao = new ScoresDAO(db);
        UsersDAO uDAO = new UsersDAO(db);

        // if empty
        List<Quizzes> allQuizzes = quizDao.getAllQuizzess();
        if (allQuizzes.isEmpty()) {
            System.out.println(ColorCodes.colorString("There are no quizzes yet. Please come back later.", ColorCodes.YELLOW));
            System.out.println("");
        } else {
            
            // Print quiz menu
            String quizMenu = "Select a quiz to view it's leaderboard:\n";
            for (int i = 0; i < allQuizzes.size(); i++) {
                Quizzes q = allQuizzes.get(i);
                quizMenu += (i + 1) + ") " + q.getTitle() + "\n";
            }

            // get the quiz id
            int quizChoice = InputHandling.intRange(reader, quizMenu, 1, allQuizzes.size());
            Quizzes chosenQuiz = allQuizzes.get(quizChoice - 1);
            int quizId = chosenQuiz.getQuizId();

            // print the top 3
            List<Scores> top3 = scoresDao.getTop3(quizId);
            ColorCodes.clearScreen();
            System.out.println("Leaderboard for: " + chosenQuiz.getTitle());
            if (top3.isEmpty()) {
                System.out.println("No scores yet for this quiz!");
            } else {
                for (int i = 0; i < top3.size(); i++) {
                    Scores s = top3.get(i);
                    String username = uDAO.getUsernameById(s.getUserId());
                    System.out.println(
                        (i+1)+") User: " + username +
                                    " | Points: " + s.getPoints() +
                                    " | Time: " + s.getTime() + "s");
                }
                System.out.println("");
            }




        }

    }

    // show my scores
    public static void myScores(Scanner reader, User userAuth) throws SQLException {

        // setup
        DbConnection db = new DbConnection();
        ScoresDAO scoresDao = new ScoresDAO(db);

        // get score list by the user
        List<Scores> myScores = scoresDao.getScoresByUser(userAuth.getUserId());
        if (myScores.isEmpty()) {
            System.out.println(ColorCodes.colorString("You have no scores recorded yet. Play a quiz to see!", ColorCodes.YELLOW));
        } else {
            System.out.println(ColorCodes.colorString("Your Scores:", ColorCodes.BLUE));
            for (Scores s : myScores) {
                System.out.println("Quiz: "+ s.getQuizId()+", Points:" +s.getPoints()+", Time: "+s.getTime()); 
            }
            System.out.println("");
        }

    }

    // play quiz game
    public static void playQuiz(Scanner reader, User userAuth) throws SQLException {

        // setup
        DbConnection db = new DbConnection();
        // QuestionsDAO qDao = new QuestionsDAO(db);
        QuizzesDAO quizDao = new QuizzesDAO(db);
        ScoresDAO scoresDao = new ScoresDAO(db);
        AnswersDAO aDao = new AnswersDAO(db);
        
        // get only quizzes with at least one question
        List<Quizzes> nonEmpty = new ArrayList<>();
        List<Quizzes> quizList = quizDao.getAllQuizzess();
        for (Quizzes q : quizList) {
            if (quizDao.quizHasQuestions(q.getQuizId())) {
                nonEmpty.add(q);
            }
        }

        // make sure the user has at least 1 quiz and 1 question
        if (nonEmpty.size() == 0){
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no quizzes to play!, Please check back later...", ColorCodes.GREEN));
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
                int quizChoice = InputHandling.intRange(reader, quizMenu, 1, nonEmpty.size());
                Quizzes chosenQuiz = nonEmpty.get(quizChoice - 1);
                int quizId = chosenQuiz.getQuizId();
                List<Questions> quizQuestions = quizDao.getQuestionsInQuiz(quizId);
                Collections.shuffle(quizQuestions); // added shuffle questions

                // Play the quiz
                int points = 0;
                long startTime = System.currentTimeMillis();
                for (Questions q : quizQuestions) {

                    if (q.getQuestionType().equals("short answer")) {
                        
                        ColorCodes.clearScreen();
                        String attempt = InputHandling.stringVerify(reader, q.getQuestionText());
                        if (aDao.isShortCorrect(q.getQuestionId(), attempt)) {
                            points++;
                        }

                    }
                     else if(q.getQuestionType().equals("multiple")) {

                        // print options
                        ColorCodes.clearScreen();
                        System.out.println(q.getQuestionText());
                        List<Options> options = aDao.getOptionsByQuestion(q.getQuestionId());
                        for (int i = 0; i < options.size(); i++) {
                            System.out.println((i + 1) + ") " + options.get(i).getOptionText());
                        }

                        int choice = InputHandling.intRange(reader, "Select your answer:\n", 1, options.size());
                        int selected = options.get(choice - 1).getOptionId();
                        if (aDao.isMultipleCorrect(q.getQuestionId(), selected)) {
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
                scoresDao.addScore(userAuth.getUserId(), quizId, points, time);
                ColorCodes.clearScreen();
                String result = "Quiz complete! Your score: " + points + "/" + quizQuestions.size();
                System.out.println(ColorCodes.colorString(result, ColorCodes.GREEN));
                System.out.println("");
                





        }
     
    
    
    }

   
    
}
