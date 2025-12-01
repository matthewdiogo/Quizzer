package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Questions;
import database2.quizproject.classes.Quizzes;
import database2.quizproject.classes.User;
import database2.quizproject.dao.QuestionsDAO;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

/**
 * Helper class for QuestionCreator
 * this class only has 2 long methods (add/remove a question from a quiz)
 * its long because I go in depth to make sure any exceptions can be addressed
 * @author: Matthew Maldari
 */

public class QuestionManager {

    // fields
    private QuestionsDAO qDao;
    private QuizzesDAO quizDao;
    private Scanner reader;
    private User userAuth;

    // constructor
    public QuestionManager(QuestionsDAO qDao, QuizzesDAO quizDao, Scanner reader, User userAuth) {
        this.qDao = qDao;
        this.quizDao = quizDao;
        this.reader = reader;
        this.userAuth = userAuth;
    }

    public void addQuestionToQuiz() throws SQLException {

        // setup user's questions & quiz lists
        List<Questions> questionsList = this.qDao.getQuestionsByUser(this.userAuth.getUserId());
        List<Quizzes> quizList = this.quizDao.getQuizzesByUser(this.userAuth.getUserId());

        // setup user's question ids available to them
        List<Integer> questionIds = new ArrayList<>();
        for (Questions q : questionsList) {
            questionIds.add(q.getQuestionId());
        }

        // setup user's quizzes available to them
        List<Integer> quizIds = new ArrayList<>();
        for (Quizzes q : quizList) {
            quizIds.add(q.getQuizId());
        }

        // make sure the user has at least 1 quiz and 1 question
        if (questionsList.size() == 0 ) {
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no questions to add!", ColorCodes.RED));
        } else if (quizList.size() == 0){
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no quizzes!", ColorCodes.RED));
        // if then, ask them to add quiestions to quizzes    
        } else {

            // print questions
            ColorCodes.clearScreen();
            String listofQuestions = "These are your questions: \n";
            for (int i = 0; i < questionsList.size(); i++) {
                Questions q = questionsList.get(i);
                listofQuestions += (i + 1) + ") " + q.getQuestionText() + " (ID: " + q.getQuestionId() + ")\n";
            }
            // get user input
            int questionNumber = InputHandling.intRange(this.reader, listofQuestions, 1, questionsList.size());

            // get the actual object instead of the numbered list input
            Questions chosenQuestion = questionsList.get(questionNumber - 1);
            int questionId = chosenQuestion.getQuestionId();


            // print quizzes
            ColorCodes.clearScreen();
            String listofQuizzes = "These are your quizzes: \n";
            for (int i = 0; i < quizList.size(); i++) {
                Quizzes q = quizList.get(i);
                listofQuizzes += (i + 1) + ") " + q.getTitle() + " (ID: " + q.getQuizId() + ")\n";
            }
            // get user input
            int quizNumber = InputHandling.intRange(this.reader, listofQuizzes, 1, quizList.size());

            // get the actual object instead of the numbered list input
            Quizzes chosenQuiz = quizList.get(quizNumber - 1);
            int quizId = chosenQuiz.getQuizId();

            // add question to a quiz
            if(this.qDao.addQuestionToQuiz(quizId, questionId)) {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("This question is already in the quiz.", ColorCodes.YELLOW));
            } else {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Added question to quiz!", ColorCodes.GREEN));

            }

           
        }
    }

    // method to remove question from a quiz
    public void removeQuestionFromQuiz() throws SQLException {

        // setup user's questions & quiz lists
        List<Questions> questionsList = this.qDao.getQuestionsByUser(this.userAuth.getUserId());
        List<Quizzes> quizList = this.quizDao.getQuizzesByUser(this.userAuth.getUserId());

       // get only quizzes with at least one question
        List<Quizzes> nonEmpty = new ArrayList<>();
        for (Quizzes q : quizList) {
            if (this.quizDao.quizHasQuestions(q.getQuizId())) {
                nonEmpty.add(q);
            }
        }

        // make sure the user has at least 1 quiz and 1 question
        if (questionsList.size() == 0 ) {
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no questions to remove!", ColorCodes.RED));
        // no quizzes    
        } else if (quizList.size() == 0){
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You have no quizzes!", ColorCodes.RED));
        // if then, ask them to add quiestions to quizzes    
        } else if (nonEmpty.size() == 0) {
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("You haven't added any questions to any quiz yet!", ColorCodes.RED));
        } else {

            // print non-empty quizzes
            ColorCodes.clearScreen();
            String listofQuizzes = "These are your quizzes: \n";
            for (int i = 0; i < nonEmpty.size(); i++) {
                Quizzes q = nonEmpty.get(i);
                listofQuizzes += (i + 1) + ") " + q.getTitle() + " (ID: " + q.getQuizId() + ")\n";
            }
            // get user input
            int quizNumber = InputHandling.intRange(this.reader, listofQuizzes, 1, nonEmpty.size());

            // get the actual object instead of the numbered list input
            Quizzes chosenQuiz = nonEmpty.get(quizNumber - 1);
            int quizId = chosenQuiz.getQuizId();

            List<Questions> quizQuestions = this.quizDao.getQuestionsInQuiz(quizId);

            // print questions inside of selected quiz
            ColorCodes.clearScreen();
            String listofQuestions = "These are your questions in this quiz: \n";
            for (int i = 0; i < quizQuestions.size(); i++) {
                Questions q = quizQuestions.get(i);
                listofQuestions += (i + 1) + ") " + q.getQuestionText() + " (ID: " + q.getQuestionId() + ")\n";
            }
            // get user input
            int questionNumber = InputHandling.intRange(this.reader, listofQuestions, 1, quizQuestions.size());

            // get the actual object instead of the numbered list input
            Questions chosenQuestion = quizQuestions.get(questionNumber - 1);
            int questionId = chosenQuestion.getQuestionId();

            // add question to a quiz
            this.qDao.removeQuestionFromQuiz(quizId, questionId);
            ColorCodes.clearScreen();
            System.out.println(ColorCodes.colorString("Removed question from quiz!", ColorCodes.RED));

           
        }


    }
    
}
