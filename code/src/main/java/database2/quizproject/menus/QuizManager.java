package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Quizzes;
import database2.quizproject.classes.User;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.dao.UsersDAO;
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
                    System.out.println("You have no quizzes.");
                } else {
                    for (Quizzes q : list) {
                        System.out.println("ID: " + q.getQuizId() + ": Title: " + q.getTitle() + ", creator: " + q.getCreatedby());
                    }
                }    

            // Create a question
            } else if (choice == 2) {
                QuestionCreator.create(reader,userAuth);
            }

            // Create a quiz
            else if (choice == 3) {
                
            }
               
            // Delete a quiz
            else if (choice == 4) {
                
            }

            // Go back to previous menu
            else if (choice == 5) {
                System.out.println("Leaving menu...");
                break;
            }
        }


    }
    
}
