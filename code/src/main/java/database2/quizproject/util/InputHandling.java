package database2.quizproject.util;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Helper class to ask user messages, handle user inputs
 * @author: Matthew Maldari
 */

public class InputHandling {

    /**
     * Helper method to ask user password & make sure its not empty, no whitespaces, and follows requirements
     * @param reader to import scanner
     * @param message used to easily print the message from the method
     * @returns String password
     */
    public static String passVerify(Scanner reader, String message) {

        while(true) {

            String password = "";

            // prints message
            System.out.println(message);

            // asks user
            password = reader.nextLine();

            // counts
            int upper = 0;
            int lower = 0;
            int num = 0;
            boolean isValid = false;

            // check if pass has at least 1 upper, lower and num chars
            for (int i=0; i<password.length(); i++){
                char c = password.charAt(i);
                if (c >= 'A' && c <= 'Z') {
                    upper++;
                }
                if (c >= 'a' && c <= 'z') {
                    lower++;
                }
                if (c >= '0' && c <= '9') {
                    num++;
                }
            }

            // if length over 3 and at least of each type
            if (password.length() >= 3 && upper>=1 && lower>=1 && num>=1) {
                isValid = true;
            } 

            // checks
			if (password.isEmpty()){
                 ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Input can't be empty!", ColorCodes.RED));
            } else if (password.contains(" ")) {
                 ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Input can't have spaces!", ColorCodes.RED));
            } else if (!isValid) {
                 ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Password requirements not met!", ColorCodes.RED));
            } else {
                return password;
			}
        }
    }




    // veryfy string input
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
                System.out.println(ColorCodes.colorString("Input can't be empty!", ColorCodes.RED));
			}
			
        }
    }

    // mask password in transit
    public static String readPassword(Scanner reader, String message) {

        String input = "";

        while(true) {

            // prints message
            System.out.println(message);

            // asks user
            char pw[] = System.console().readPassword();
            input = new String(pw);
        
            // verify string
			if (!input.isEmpty()){
                return input;
			} else {
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Input can't be empty!", ColorCodes.RED));
			}
			
        }
    }

    // intRange - makes sure input is in range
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
                    System.out.println(ColorCodes.colorString("Input must be between: "+min+" and "+max+".", ColorCodes.RED));
				}
			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing
                ColorCodes.clearScreen();
                System.out.println(ColorCodes.colorString("Invalid input. Please enter a number between: "+min+" and "+max+".", ColorCodes.RED));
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
                    System.out.println(ColorCodes.colorString("Can't be zero or negative number.", ColorCodes.RED));
                    
				} else {
                     return choice;
                    
				}

			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing 
                ColorCodes.clearScreen();    
                System.out.println(ColorCodes.colorString("Invalid input. Please enter a number.", ColorCodes.RED));
				reader.nextLine(); // clear input
            }

        }
    }



}
