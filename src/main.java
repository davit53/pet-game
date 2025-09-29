import javax.swing.*;
import java.io.*;

/**
 * @author Davit Najaryan
 * @date March 18, 2025
 * @description This is the main class from which the game will be launched
 */

public class main {
    
        static long startTime;
    public static void main(String[] args){

        //get global start time
        startTime = System.currentTimeMillis();

        //display main menu
        SwingUtilities.invokeLater(() -> new MainMenu(startTime));

    }

}
