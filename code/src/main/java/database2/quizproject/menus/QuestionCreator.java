package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.Answers;
import database2.quizproject.classes.Options;
import database2.quizproject.classes.Questions;
import database2.quizproject.classes.User;
import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.OptionsDAO;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;

public class QuestionCreator {

    public static void create(Scanner reader, User userAuth) throws SQLException {

        ColorCodes.clearScreen();
        System.out.println("Welcome to question creator, what type of question would you like to create?:");
        int choice = InputHandling.intRange(reader, "\n1. Multiple Choice\n2. Short Answer\n3. Quit", 1, 3);

        if (choice == 1) {
            multiple(reader, userAuth);

        } else if (choice == 2) {
            shortAnswer(reader, userAuth);
        // Go back
        } else if (choice == 3) {
            System.out.println("Going back...");
        }

    }

    public static void multiple(Scanner reader, User userAuth) throws SQLException {

        // setup
        DbConnection db = new DbConnection();
        QuestionsDAO qDao = new QuestionsDAO(db);
        OptionsDAO oDao = new OptionsDAO(db);

        // create question and text
        ColorCodes.clearScreen();
        String text = InputHandling.stringVerify(reader, "Enter the question text:");
        Questions question = new Questions(text, "multiple", userAuth.getUserId());
        qDao.addQuestion(question);

        ColorCodes.clearScreen();
        int numOptions = InputHandling.intVerify(reader, "How many options?");
        while (!(numOptions >= 2)) {
            ColorCodes.clearScreen();
            numOptions = InputHandling.intVerify(reader, "Needs to be 2 or more!");
        }

        for (int i = 1; i <= numOptions; i++) {
            String optText = InputHandling.stringVerify(reader, "Enter text for option " + i + ":");
            boolean isCorrect = InputHandling.intRange(reader, "Is this option correct? (1=Yes, 2=No)", 1, 2) == 1;

            Options opt = new Options(question.getQuestionId(), optText, isCorrect);
            oDao.addOption(opt);
        }

        System.out.println("Multiple-choice question created.");

    }


    public static void shortAnswer(Scanner reader, User userAuth) throws SQLException {
        
        // setup
        DbConnection db = new DbConnection();
        QuestionsDAO qDao = new QuestionsDAO(db);
        AnswersDAO aDao = new AnswersDAO(db);

        String text = InputHandling.stringVerify(reader, "Enter the question text:");
        Questions question = new Questions(text, "short answer", userAuth.getUserId());
        qDao.addQuestion(question);

        String correct = InputHandling.stringVerify(reader, "Enter the question answer:");
        Answers answer = new Answers(question.getQuestionId(), correct);
        aDao.addShortAnswer(answer);

        System.out.println("Short-answer question created.");
    
    }


    
}
