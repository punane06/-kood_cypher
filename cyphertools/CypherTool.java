package cyphertools;

import helpers.InputHelper;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CypherTool {

    private static final int BACON_BLOCK = 5;

    private static final String[] BACON_TABLE = {
        "AAAAA", "AAAAB", "AAABA", "AAABB", "AABAA", "AABAB", "AABBA", "AABBB", // A, B, C, D, E, F, G, H
        "ABAAA", "ABAAB", "ABABA", "ABABB", "ABBAA", "ABBAB", "ABBBA", "ABBBB", // I, J, K, L, M, N, O, P
        "BAAAA", "BAAAB", "BAABA", "BAABB", "BABAA", "BABAB", "BABBA", "BABBB", // Q, R, S, T, U, V, W, X
        "BBAAA", "BBAAB"                                                        // Y, Z
    };

    private static final Map<String, Character> BACON_DECODE = initializeBaconDecode();

    private static Map<String, Character> initializeBaconDecode() {
        Map<String, Character> map = new HashMap<>();

        for (int i = 0; i < BACON_TABLE.length; i++) {
            map.put(BACON_TABLE[i], (char) ('A' + i));
        }

        return Collections.unmodifiableMap(map); // immutable
    }

    public static void main(String[] args) {
        // TO DO
    }

    public static InputData getInput() {
        InputData data = new InputData();

        // TO DO

        return data;
    }


    // ==============  ROT13  ==============

    public static String encryptRot13(String s) {
        String encrypted = "";

        // TO DO

        return encrypted;
    }

    public static String decryptRot13(String s) {
        // ROT13 is symmetrical encryption method. Therefore decryption is done by encrypting the string again.
        return encryptRot13(s);
    }


    // ==============  Atbash  ==============
    
    public static String encryptAtbash(String s) {
        String encrypted = "";

        // TO DO

        return encrypted;
    }

    public static String decryptAtbash(String s) {
        // Atbash is a symmetrical encryption method. Therefore decryption is done by encrypting the string again.
        return encryptAtbash(s);
    }


    // ==============  Baconian  ==============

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
