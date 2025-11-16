package database2.quizproject.util;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Helper class to ask user messages, handle user inputs
 * text/bg on gitbash console
 * Sources for color codes: https://en.wikipedia.org/wiki/ANSI_escape_code#8-bit
 * 
 * @author: Matthew Maldari
 */


public class InputHandling {

    public static String stringVerify(Scanner reader, String message) {
        
        String input = "";

        while(true) {

            // prints message
            System.out.println(message);

            // asks user
            input = reader.nextLine().trim();
        
            // verify string
			if (!input.isEmpty()){
                return input.toLowerCase(); // handle lowercase here
			} else {
                ColorCodes.clearScreen();
				System.out.println("Input can't be empty!");
			}
			
        }
    }

    public static int intRange(Scanner reader, String options, int min, int max) {
        
        int choice = 0;
        while(true) {

            // ask
            System.out.println(options);

            try {
                // read
				choice = reader.nextInt();
                reader.nextLine(); // clear

                // verify
				if (choice >= min && choice <= max){
                    return choice;
				} else {
                    // int not in range
                    ColorCodes.clearScreen();
					System.out.println("Input must be between: "+min+" and "+max+".");
				}
			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing
                ColorCodes.clearScreen();     
				System.out.println("Invalid input. Please enter a number between: "+min+" and "+max+".");
				reader.nextLine(); // clear input
            }

        }
    }

    // assures input is 1 and up, and catches exceptions
    public static int intVerify(Scanner reader, String message) {
        
        int choice = 0;
        while(true) {

            // ask
            System.out.println(message);

            try {
                // read
				choice = reader.nextInt();
                reader.nextLine(); // clear
               
                if (choice <= 0){
                    ColorCodes.clearScreen();
					System.out.println("Can't be zero or negative number.");
				} else {
                     return choice;
                    
				}

			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing 
                ColorCodes.clearScreen();    
				System.out.println("Invalid input. Please enter a number.");
				reader.nextLine(); // clear input
            }

        }
    }



}
