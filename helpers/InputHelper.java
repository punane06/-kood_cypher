package helpers;

import java.util.Scanner;

/**
 * Console input helper for the Cypher Tool.
 *
 * Rules:
 * - Type "exit" at any prompt to quit the program immediately.
 * - Inputs are trimmed; empty inputs are rejected.
 */
public class InputHelper {

     private static final Scanner SC = new Scanner(System.in);

     public static void printHeader() {
          System.out.println("Welcome to the CypherTool!");
          System.out.println();
     }

     /**
      * Ask the user to choose operation.
      * @return "encrypt" or "decrypt". null, if user enters "exit"
      */
     public static String promptOperation() {
          while (true) {
               System.out.println("Select operation:");
               System.out.println("1. Encrypt");
               System.out.println("2. Decrypt");

               String line = readLine();

               if (line == null)
                    return null; // exit
               if (line.matches("[1-2]")) {
                    return line.equals("1") ? "encrypt" : "decrypt";
               }
               System.out.println("Invalid choice. Type 1 or 2, or 'exit' to quit.\n");
          }
     }

     /**
      * Ask the user to choose cypher method.
      * @return "rot13", "atbash" or "baconian" based on selection. null, if user enters exit
      */
     public static String promptCypher() {
          while (true) {
               System.out.println();
               System.out.println("Select cypher:");
               System.out.println("1. ROT13");
               System.out.println("2. Atbash");
               System.out.println("3. Baconian");

               String line = readLine();

               if (line == null)
                    return null; // exit

               switch (line) {
                    case "1":
                         return "rot13";
                    case "2":
                         return "atbash";
                    case "3":
                         return "baconian";
                    default:
                         System.out.println("Invalid choice. Type 1, 2, or 3, or 'exit' to quit.\n");
               }
          }
     }

     /**
     * Prompt for a non-empty message.
     *
     * @return the trimmed input message, or null if user requests exit
     */
     public static String promptMessage() {
          while (true) {
               System.out.println();
               System.out.println("Enter the message:");

               String s = readLineRaw();

               if (s == null)
                    return null; // exit

               String trimmed = s.trim();

               if (!trimmed.isEmpty())
                    return trimmed;

               System.out.println("Message cannot be empty. Please try again, or type 'exit' to quit.\n");
          }
     }

     /**
     * Reads a line from console, trims it and handles 'exit' command.
     *
     * @return the trimmed input line, or null if exit is requested
     */
     private static String readLine() {
          String s = readLineRaw();
          if (s == null)
               return null;
          return s.trim();
     }

    /**
     * Reads a raw line from console and handles 'exit' command (case insensitive).
     *
     * @return the raw input line, or null if exit is requested
     */
     private static String readLineRaw() {
          String line = SC.nextLine();

          if (line.trim().equalsIgnoreCase("exit")) // exit command is case insensitive
               return null;

          return line;
     }
}
