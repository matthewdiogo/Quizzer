package database2.quizproject.menus;

import java.sql.SQLException;
import java.util.Scanner;

import database2.quizproject.classes.User;
import database2.quizproject.util.InputHandling;

public class QuestionCreator {

    public static void create(Scanner reader, User userAuth) throws SQLException {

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
    
    
    }


    public static void shortAnswer(Scanner reader, User userAuth) throws SQLException {
    
    
    }


    
}
