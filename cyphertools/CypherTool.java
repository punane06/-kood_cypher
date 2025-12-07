package cyphertools;

import helpers.InputHelper;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * This class provides implementation of 3 cypher methods: ROT13, Atbash and Baconian.
 * 
 *  - ROT13: Shifts each letter by 13 positions.
 *  - Atbash: Takes the mirrored character from the alphabet
 *  - Baconian: Encodes each letter as 5 character blocks of A and B
 */
public class CypherTool {

    // ===== CONSTANTS =====
    
    /** Each Baconian block is 5 characters long */
    private static final int BACON_BLOCK = 5;

    /** Mapping table for A...Z characters to Baconian codes. Index 0 -> A, 1 -> B, .... */
    private static final String[] BACON_TABLE = {
        "AAAAA", "AAAAB", "AAABA", "AAABB", "AABAA", "AABAB", "AABBA", "AABBB", // A, B, C, D, E, F, G, H
        "ABAAA", "ABAAB", "ABABA", "ABABB", "ABBAA", "ABBAB", "ABBBA", "ABBBB", // I, J, K, L, M, N, O, P
        "BAAAA", "BAAAB", "BAABA", "BAABB", "BABAA", "BABAB", "BABBA", "BABBB", // Q, R, S, T, U, V, W, X
        "BBAAA", "BBAAB"                                                        // Y, Z
    };

    /** Mapping table for Baconian codes to A...Z chars */
    private static final Map<String, Character> BACON_DECODE = initializeBaconDecode();

    private static Map<String, Character> initializeBaconDecode() {
        Map<String, Character> map = new HashMap<>();

        for (int i = 0; i < BACON_TABLE.length; i++) {
            map.put(BACON_TABLE[i], (char) ('A' + i));
        }

        return Collections.unmodifiableMap(map); // immutable
    }

    public static void main(String[] args) {
        InputHelper.printHeader();

        while (true) {
            InputData data = getInput();

            if (data == null || data.exit) {
                break;
            }

            switch (data.cypher) {
                case "baconian": {
                    if ("encrypt".equals(data.operation)) {
                        String result = encryptBaconian(data.message);
                        System.out.println();
                        System.out.println("Encrypted message (Baconian):");
                        System.out.println(result);
                    } else { // decrypt
                        String result = decryptBaconian(data.message);
                        System.out.println();
                        System.out.println("Decrypted message (Baconian):");
                        System.out.println(result);
                    }
                    System.out.println();
                    break;
                }
                case "rot13": {
                    if ("encrypt".equals(data.operation)) {
                        String result = encryptRot13(data.message);
                        System.out.println();
                        System.out.println("Encrypted message (ROT13):");
                        System.out.println(result);
                    } else { // decrypt
                        String result = decryptRot13(data.message);
                        System.out.println();
                        System.out.println("Decrypted message (ROT13):");
                        System.out.println(result);
                    }
                    System.out.println();
                    break;
                }
                case "atbash": {
                    if ("encrypt".equals(data.operation)) {
                        String result = encryptAtbash(data.message);
                        System.out.println();
                        System.out.println("Encrypted message (Atbash):");
                        System.out.println(result);
                    } else { // decrypt
                        String result = decryptAtbash(data.message);
                        System.out.println();
                        System.out.println("Decrypted message (Atbash):");
                        System.out.println(result);
                    }
                    System.out.println();
                    break;
                }
                default:
                    System.out.println("Unknown cypher. Please try again.\n");
            }
        }

        System.out.println("Goodbye!");
    }

    /**
     * Prompts user for input parameters needed for encryption/decryption operations.
     * Collects operation type (encrypt/decrypt), cipher method, and the message to process.
     *
     * @return InputData object containing user's input, or object with exit=true if user chose to exit
     */
    public static InputData getInput() {
        InputData data = new InputData();

        String operation = InputHelper.promptOperation();
        if (operation == null) { // user typed exit
            data.exit = true;
            return data;
        }

        String cypher = InputHelper.promptCypher();
        if (cypher == null) {
            data.exit = true;
            return data;
        }

        String message = InputHelper.promptMessage();
        if (message == null) {
            data.exit = true;
            return data;
        }

        data.operation = operation;
        data.cypher = cypher;
        data.message = message;
        return data;
    }

    // ============== ROT13 ==============

    public static String encryptRot13(String s) {
        //String encrypted = "";

        // StringBuilder object 
        StringBuilder result = new StringBuilder();

        for (int i = 0; i< s.length(); i++) {
            char c = s.charAt(i);

            // Encrypt lowercase letters
            if (c >= 'a' && c <= 'z') {
                //Et ei läheks tähestikust üle
                result.append(rotate(c, 'a', 13));
            } else if (c >= 'A' && c <= 'Z') {
                // Encrypt uppercase letters
                result.append(rotate(c, 'A', 13));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    //-------------- Helper method to rotate characters -------------
    private static char rotate(char c, char base, int shift) {
        
        //Find leatter's position (0-25)
        int originalPosition = c - base;
        
        //Shifts the position and applies modulus 26 to rotate back to the origin
        int newPosition = (originalPosition + shift) % 26;
        
        //Change the nwe position back to an ASCII character
        return (char) (base + newPosition);
    }

    
    public static String decryptRot13(String s) {
        // ROT13 is symmetrical encryption method. Therefore decryption is done by
        // encrypting the string again.
        return encryptRot13(s);
    }

    // ============== Atbash ==============

    public static String encryptAtbash(String s) {
        String encrypted = "";

        // Rakendada Atbash (A <–> Z, B <–> Y, a <–> z jne)
        for (char c : s.toCharArray()) {

            // Suurtähed
            if (c >= 'A' && c <= 'Z') {
                encrypted += (char) ('Z' - (c - 'A'));

                // Väiketähed
            } else if (c >= 'a' && c <= 'z') {
                encrypted += (char) ('z' - (c - 'a'));

                // Mitte-tähed lisatakse muutmata
            } else {
                encrypted += c;

            }

        }

        return encrypted;
    }

    public static String decryptAtbash(String s) {
        // Atbash is a symmetrical encryption method. Therefore decryption is done by
        // encrypting the string again.
        return encryptAtbash(s);
    }

    // ============== Baconian ==============

    /**
     * Encrypts a string into Baconian string. Each A-Z and a-z character as a 5-character block from the BACON_TABLE.
     * Non-letter characters are copied as-is.
     * 
     * @param s String to encrypt
     * @return Decrypted string
     * */
    public static String encryptBaconian(String s) {
        StringBuilder encrypted = new StringBuilder(s.length() * BACON_BLOCK); // Estimated max size

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            char upper = Character.toUpperCase(c);
            if (isLetter(upper)) {
                int index = upper - 'A';
                String code = BACON_TABLE[index];
                // Case preservation. If the original character was uppercase, use uppercase, otherwise lowercase
                encrypted.append(Character.isUpperCase(c) ? code : code.toLowerCase());
            } else {
                encrypted.append(c);
            }
        }

        return encrypted.toString();
    }

    /**
     * Decrypts Baconian encoded string.
     * Non Baconian blocks are copied as-is
     * 
     * @param s String to decrypt
     * @return Decrypted string
     * */
    public static String decryptBaconian(String s) {
        StringBuilder decrypted = new StringBuilder(s.length());

        for (int i = 0; i < s.length(); ) {
            if (i + BACON_BLOCK <= s.length()) {
                String partial = s.substring(i, i + BACON_BLOCK);
                if (isBaconChunk(partial)) {
                    String upperPart = partial.toUpperCase();
                    Character letter = BACON_DECODE.get(upperPart); // null if not found
                    if (letter != null) {
                        // Case by first character of the chunk
                        char out = Character.isLowerCase(partial.charAt(0)) ? Character.toLowerCase(letter) : letter;
                        decrypted.append(out);
                        i += BACON_BLOCK;
                        continue;
                    }
                }
            }
            // Not a valid bacon block; copy one character as is
            decrypted.append(s.charAt(i));
            i++;
        }

        return decrypted.toString();
    }

    // ================= Helpers =================

    /**
     * Checks if a string is a valid Baconian cipher block (5 characters of only A/B or a/b).
     *
     * @param s String to check
     * @return true if string is a valid Baconian block, false otherwise
     */
    private static boolean isBaconChunk(String s) {
        if (s.length() != BACON_BLOCK) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != 'A' && c != 'B' && c != 'a' && c != 'b') return false;
        }
        return true;
    }

    private static boolean isLetter(char c) {
        return isUpperCase(c) || isLowerCase(c);
    }

    private static boolean isUpperCase(char c) {
        return c >= 'A' && c <= 'Z';
    }

    private static boolean isLowerCase(char c) {
        return c >= 'a' && c <= 'z';
    }

}
