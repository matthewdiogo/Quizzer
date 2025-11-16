package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Quizzes;
import database2.quizproject.classes.User;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.DbConnection;
import database2.quizproject.util.InputHandling;

public class QuizManager {

    // manage user Menu
    public static void menu(Scanner reader, User userAuth) throws SQLException {

        DbConnection db = new DbConnection();
        QuizzesDAO dao = new QuizzesDAO(db);

        boolean manageQuizMenu = true;

        while (manageQuizMenu) {

            // users menu
            System.out.println("Manage Quizzes and Questions:");
            int choice = InputHandling.intRange(reader, "\n1. List all my quizzes\n2. Create a Question\n3. Create a Quiz\n4. Delete a Quiz\n5. Go back", 1, 5);
            
            // List all my quizzes
            if (choice == 1) {
                
                List<Quizzes> list = dao.getAllQuizzess();
                if (list.size() == 0) {
                    ColorCodes.clearScreen();
                    System.out.println("You have no quizzes.");
                } else {
                    for (Quizzes q : list) {
                        System.out.println("ID: " + q.getQuizId() + ": Title: " + q.getTitle() + ", creatorID: " + q.getCreatedBy());
                    }
                }    

            // Create a question
            } else if (choice == 2) {
                QuestionCreator.create(reader,userAuth);
            }

            // Create a quiz
            else if (choice == 3) {
                ColorCodes.clearScreen();
                String title = InputHandling.stringVerify(reader, "Enter the quiz name: ");
                Quizzes newQuiz = new Quizzes(title, userAuth.getUserId());
                dao.addQuiz(newQuiz);
            }
               
            // Delete a quiz
            else if (choice == 4) {
                ColorCodes.clearScreen();
                // go back if only user in db
                if (dao.getQuizzesByUser(userAuth.getUserId()).size() == 0) {
                    System.out.println("You have no quizzes to delete, sorry.");
                } else {
                    // else ask
                    int delete = InputHandling.intVerify(reader, "Enter the quizID you want to delete: ");

                    // quiz doesnt exist
                    if (!dao.quizIDExists(delete)) {
                        ColorCodes.clearScreen();
                        System.out.println("ERROR: Quiz id doesnt not exist.");
                        
                    } else {
                        if(dao.deleteQuiz(delete, userAuth.getUserId())) {
                             ColorCodes.clearScreen();
                            System.out.println("You have succesfully deleted quiz with id: "+delete);
                        } else {
                             System.out.println("Something went wrong, make sure you input one of your quiz ids and try again");
                        }
                       
                    }
                }
            }

            // Go back to previous menu
            else if (choice == 5) {
                ColorCodes.clearScreen();
                System.out.println("Leaving menu...");
                break;
            }
        }


    }
    
}
