/*******************************************************************************
 * Author: Nicolas Tarrats
 * Filename: Lights.java
 * Class: CSC-111
 * Purpose:
 * 
 * Pseudocode:
 * Initialize new Bulb object (lightBulb)
 * Print bulb state via .check() which compares Bulb.state() to a boolean var
 *          and chooses between 2 String outputs depending on true/false
 * Turn lightbulb on using .on()
 * Print bulb state via .check() which compares Bulb.state() to a boolean var
 *          and chooses between 2 String outputs depending on true/false
 * Turn lightbulb off using .off()
 * Print bulb state via .check() which compares Bulb.state() to a boolean var
 *          and chooses between 2 String outputs depending on true/false
 * Turn lightbulb on using .on()
 * Print bulb state via .check() which compares Bulb.state() to a boolean var
 ******************************************************************************/
package lights;
import java.util.Scanner;
import bulb.*;

public class Lights {
    public static void main(String[] args) {
        
        // Declares & initializes variables, object, and scanner
        String input;
        final String KEYWORD = "claim";
        final String COMMANDS = "Below are some commands to try:\n\"on\", \"off\", "
                + "\"check\" " + "and \"terminate\"";
        
        Bulb lightBulb = new Bulb();
        Scanner keyboard = new Scanner(System.in);
        
        // Initial prompting for user
        System.out.println("Welcome to the lightbulb tester.\nPlease claim your "
                + "lightbulb by typing \"claim\".");
        
        // Waits until user types "claim", then displays a list of available
        //      commands and breaks loop.
        while (keyboard.hasNext()) {
            input = keyboard.next();
            if (input.equalsIgnoreCase(KEYWORD)) {
                System.out.println("\nCongratulations on claiming your lightbulb.\n"
                + COMMANDS);
                break;
            }
            else {
                System.out.println("\nPlease type \"claim\" to claim your lightbulb.");
                keyboard.nextLine();
            }
        }
        
        // Waits until user attempts to inputs a command. Executes the
        //      respective case based on keyboard input. Loops until "terminate"
        //      command is used to kill program.
        while (keyboard.hasNext()) {
            switch(input = keyboard.next()) {
                case "on":
                    lightBulb.on();
                    System.out.println("\nThe light is now on. Try another command.\n"
                     + COMMANDS);
                    break;
                case "off":
                    lightBulb.off();
                    System.out.println("\nThe light is now off. Try another command.\n"
                     + COMMANDS);
                    break;
                case "check":
                    System.out.println("\n" +lightBulb.check() + " Try another command.\n"
                     + COMMANDS);
                    break;
                case "terminate":
                    System.out.println("\nThanks for using the lightbulb tester. "
                        + "Goodbye.");
                    System.exit(0);
                default:
                    System.out.println("\nYou typed " + input + ". Please enter "
                            + "a valid command.\n" + COMMANDS);
                    break;
            }
            keyboard.nextLine();
        }
    }
}
