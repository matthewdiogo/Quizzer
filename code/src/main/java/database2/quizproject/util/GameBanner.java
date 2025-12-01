package database2.quizproject.util;

/**
 * Helper class to print game banner
 * website used to generate banner: https://patorjk.com/software/taag/#p=display&f=3D+Diagonal&t=Quizzer&x=vbComment&v=4&h=4&w=80&we=false
 * @author: Matthew Maldari
 */

public class GameBanner {

    // game banner
    public static final String GAME_BANNER = """                                                                              
'                                                                                         
'                                                                                         
'        ,----..                                                                          
'       /   /   \\                    ,--,                                                 
'      /   .     :            ,--, ,--.'|          ,----,       ,----,            __  ,-. 
'     .   /   ;.  \\         ,'_ /| |  |,         .'   .`|     .'   .`|          ,' ,'/ /| 
'    .   ;   /  ` ;    .--. |  | : `--'_      .'   .'  .'  .'   .'  .'   ,---.  '  | |' | 
'    ;   |  ; \\ ; |  ,'_ /| :  . | ,' ,'|   ,---, '   ./ ,---, '   ./   /     \\ |  |   ,' 
'    |   :  | ; | '  |  ' | |  . . '  | |   ;   | .'  /  ;   | .'  /   /    /  |'  :  /   
'    .   |  ' ' ' :  |  | ' |  | | |  | :   `---' /  ;--,`---' /  ;--,.    ' / ||  | '    
'    '   ;  \\; /  |  :  | : ;  ; | '  : |__   /  /  / .`|  /  /  / .`|'   ;   /|;  : |    
'     \\   \\  ',  . \\ '  :  `--'   \\|  | '.'|./__;     .' ./__;     .' '   |  / ||  , ;    
'      ;   :      ; |:  ,      .-./;  :    ;;   |  .'    ;   |  .'    |   :    | ---'     
'       \\   \\ .'`--"  `--`----'    |  ,   / `---'        `---'         \\   \\  /           
'        `---`                      ---`-'                              `----'            
'                                                                                                                                                                        
                                            © 2025 Matthew Maldari. All rights reserved.                                                  
                                                        
""";


    // changed banner color to blue
    public static final String COLORED_BANNER = ColorCodes.colorString(GAME_BANNER, ColorCodes.BLUE);

    // method to call colored game banner, this method will be used with clear screen
    public static void gameBanner() {
		System.out.println(GameBanner.COLORED_BANNER);
	}             

    
}

