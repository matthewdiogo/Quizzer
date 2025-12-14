package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.Answers;
import database2.quizproject.classes.Options;
import database2.quizproject.classes.Questions;
import database2.quizproject.classes.User;
import database2.quizproject.dao.AnswersDAO;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class for app to manage question creation and menu
 * @author: Matthew Maldari
 */


public class QuestionCreator {


    // fields
    private QuestionsDAO qDao;
    private AnswersDAO aDao;
    private QuestionManager questionManager;
    private Scanner reader;
    private User userAuth;

    // constrcutor
    public QuestionCreator(QuestionsDAO qDao, AnswersDAO aDao, QuestionManager questionManager, Scanner reader, User userAuth) {
        this.qDao = qDao;
        this.aDao = aDao;
        this.questionManager = questionManager;
        this.reader = reader;
        this.userAuth = userAuth;
    }

    public void menu() throws SQLException {

        // menu loop for questions menu
        boolean menu = true;
        while (menu) {
            System.out.println(ColorCodes.colorString("Question settings:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 📝 Create Multiple Choice\n2. ✏️  Create Short Answer\n3. ➕ Add question to a quiz.\n4. ❌ Remove a question from a quiz.\n5. ⬅️  Go back", 1, 5);
            // create multiple
            if (choice == 1) {
                ColorCodes.clearScreen();
                multiple();
            // create short
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                shortAnswer();
            // Add question to quiz
            } else if (choice == 3) {
                ColorCodes.clearScreen();
                questionManager.addQuestionToQuiz();
                
            }// Remove question from quiz
            else if (choice == 4) {
                ColorCodes.clearScreen();
                questionManager.removeQuestionFromQuiz();
            }
            // Go back
            else if (choice == 5) {
                ColorCodes.clearScreen();
                menu = false;
            }
        }

    }

    // create multiple choice question
    public void multiple() throws SQLException {

        // create question and text
        ColorCodes.clearScreen();
        String text = InputHandling.stringVerify(reader, "Enter the question text:");
        Questions question = new Questions(text, "multiple", userAuth.getUserId());
        this.qDao.addQuestion(question);

        ColorCodes.clearScreen();
        int numOptions = InputHandling.intVerify(reader, "How many options?");
        System.out.println("");
        while (!(numOptions >= 2)) {
            ColorCodes.clearScreen();
            String warning = ColorCodes.colorString("Needs to be 2 or more!", ColorCodes.RED);
            numOptions = InputHandling.intVerify(reader, warning);
            
        }

        for (int i = 1; i <= numOptions; i++) {
            String optText = InputHandling.stringVerify(reader, "Enter text for option " + i + ":");
            System.out.println("");
            boolean isCorrect = InputHandling.intRange(reader, "Is this option correct? (1=Yes, 2=No)", 1, 2) == 1;
            System.out.println("");

            Options opt = new Options(question.getQuestionId(), optText, isCorrect);
            // keep adding
            this.qDao.addOption(opt);
        }

        ColorCodes.clearScreen();
        System.out.println(ColorCodes.colorString("Multiple-choice question created.", ColorCodes.GREEN));
        System.out.println("");

    }

    // create shortAnswer
    public void shortAnswer() throws SQLException {

        // ask user question
        ColorCodes.clearScreen();
        String text = InputHandling.stringVerify(this.reader, "Enter the question text:");
        Questions question = new Questions(text, "short answer", this.userAuth.getUserId());
        this.qDao.addQuestion(question);

        // ask user answer
        ColorCodes.clearScreen();
        String correct = InputHandling.stringVerify(this.reader, "Enter the question answer:");

        // create answer
        Answers answer = new Answers(question.getQuestionId(), correct);
        this.aDao.addShortAnswer(answer);
        ColorCodes.clearScreen();
        System.out.println(ColorCodes.colorString("Short-answer question created.", ColorCodes.GREEN));
        System.out.println("");
    
    }

    


    
}
