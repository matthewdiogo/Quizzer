package database2.quizproject.util;
import java.util.InputMismatchException;
import java.util.Scanner;

// this class will serve to reduce repetitive code
// i will instead handle user exceptions here instead to make sure theres no crashes
// in this program i only ask the user for either int input or String input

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
					System.out.println("Menu choices must be between: "+min+" and "+max+".");
				}
			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing 
				System.out.println("Invalid input. Please enter a number between: "+min+" and "+max+".");
				reader.nextLine(); // clear input
            }

        }
    }

    public static int intVerify(Scanner reader, String ask) {
        
        int choice = 0;
        while(true) {

            // ask
            System.out.println(ask);

            try {
                // read
				choice = reader.nextInt();
                reader.nextLine(); // clear
                return choice;

			} catch (InputMismatchException e) { // this is to avoid the user typing anything but a number
					// imported java.util.InputMismatchException above
					// this makes sure the program doesnt crash when typing other caracters
					// will check-in if were allowed to use, its a very small thing 
				System.out.println("Invalid input. Please enter a number.");
				reader.nextLine(); // clear input
            }

        }
    }



    
}
