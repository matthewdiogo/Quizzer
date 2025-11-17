package database2.quizproject.util;

/**
 * Helper class to store constants for ANSI color codes. To print in colored
 * text/bg on gitbash console
 * Sources for color codes: https://en.wikipedia.org/wiki/ANSI_escape_code#8-bit
 * 
 * @author: Swetha Rajagopal
 */

public class ColorCodes {

	// Standard colors
	// Text colors
	public static final String BLUE = "\u001b[34m";
	public static final String GREEN = "\u001b[32m";
	public static final String RED = "\u001b[31m";
	public static final String YELLOW = "\u001b[33m";
	public static final String WHITE = "\u001B[37m";
	public static final String BLACK = "\u001B[30m";

	// Background colours
	public static final String BLUE_BG = "\u001B[44m";
	public static final String GREEN_BG = "\u001B[42m";
	public static final String RED_BG = "\u001B[41m";
	public static final String YELLOW_BG = "\u001B[43m";

	/**
	 * Custom colors - To use custom colors use the following format and replace r,
	 * g, b with
	 * the corresponding color values in the range of 0 - 255.
	 *
	 * foreground (text colors) - "\u001B[38;2;r;g;bm"
	 * background colors - "\u001B[48;2;r;g;bm"
	 * get RGB color combinations you can use serach: Color Pickers / RGB Tools
	 */
	public static final String TEXT_COLOR = "\u001B[38;2;100;20;100m";
	public static final String BG_COLOR = "\u001B[48;2;200;150;200m";

	// Reset colors
	public static final String COLOR_RESET = "\u001B[0m";

	// Clear screen
	public static final String CLEAR_SCREEN = "\033[H\033[2J";


	/**
	 Quick modification by @author Matthew Maldari
	 made a quick method to call clear screen easier
	 along with a persistent game banner
	 */
	public static void clearScreen() {
		System.out.println(ColorCodes.CLEAR_SCREEN);
		GameBanner.gameBanner();
	}

	/**
	 Quick modification by @author Matthew Maldari
	 made a quick method to color a string easier
	 by prepending the strings together
	 */
	public static String colorString(String text, String color) {
    	return color + text + COLOR_RESET;
	}

}
