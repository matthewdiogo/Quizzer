package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import database2.quizproject.classes.Quizzes;
import database2.quizproject.classes.User;
import database2.quizproject.dao.QuizzesDAO;
import database2.quizproject.util.ColorCodes;
import database2.quizproject.util.InputHandling;

public class QuizManager {


    // fields
    private QuizzesDAO quizDao;
    private Scanner reader;
    private User userAuth;

    // constrcutor
    public QuizManager(QuizzesDAO quizDao, Scanner reader, User userAuth) {
        this.quizDao = quizDao;
        this.reader = reader;
        this.userAuth = userAuth;
    }
    // manage user Menu
    public void menu() throws SQLException {

        boolean manageQuizMenu = true;

        while (manageQuizMenu) {

            // users menu
            System.out.println(ColorCodes.colorString("Quiz settings:", ColorCodes.BLUE));
            int choice = InputHandling.intRange(this.reader, "\n1. 📋 List all my quizzes\n2. ➕ Create a Quiz\n3. 🗑️  Delete a Quiz\n4. ⬅️  Go back", 1, 4);
            
            // List all my quizzes
            if (choice == 1) {
                
                List<Quizzes> list = this.quizDao.getAllQuizzess();
                if (list.size() == 0) {
                    ColorCodes.clearScreen();
                    System.out.println(ColorCodes.colorString("You have no quizzes.", ColorCodes.RED));
                } else {
                    ColorCodes.clearScreen();
                    System.out.println("Here are all your quizzes:");
                    for (Quizzes q : list) {
                        System.out.println("ID: " + q.getQuizId() + ": Title: " + q.getTitle() + ", creatorID: " + q.getCreatedBy());
                    }
                    System.out.println("");
                }
            // Create a quiz
            } else if (choice == 2) {
                ColorCodes.clearScreen();
                String title = InputHandling.stringVerify(reader, "Enter the quiz name: ");
                Quizzes newQuiz = new Quizzes(title, this.userAuth.getUserId());
                this.quizDao.addQuiz(newQuiz);
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("You have succesfully created quiz with id: "+newQuiz.getQuizId(), ColorCodes.GREEN));
                System.out.println("");
            }
               
            // Delete a quiz
            else if (choice == 3) {
                ColorCodes.clearScreen();
                // go back if only user in db
                if (this.quizDao.getQuizzesByUser(this.userAuth.getUserId()).size() == 0) {
                    System.out.println(ColorCodes.colorString("You have no quizzes to delete, sorry.", ColorCodes.RED));
                } else {
                    // else ask
                    int delete = InputHandling.intVerify(this.reader, "Enter the quizID you want to delete: ");

                    // quiz doesnt exist
                    if (!this.quizDao.quizIDExists(delete)) {
                        ColorCodes.clearScreen();
                        System.out.println(ColorCodes.colorString("ERROR: Quiz id doesnt not exist.", ColorCodes.GREEN));
                        
                    } else {
                        if(this.quizDao.deleteQuiz(delete, this.userAuth.getUserId())) {
                            ColorCodes.clearScreen();
                            System.out.println(ColorCodes.colorString("You have succesfully deleted quiz with id: "+delete, ColorCodes.GREEN));
                            System.out.println("");
                        } else {
                            ColorCodes.clearScreen();
                            System.out.println(ColorCodes.colorString("Something went wrong, make sure you input one of your quiz ids and try again", ColorCodes.GREEN));
                        }
                       
                    }
                }
            }

            // Go back to previous menu
            else if (choice == 4) {
                ColorCodes.clearScreen();
                break;
            }


        }





    }
    
}
