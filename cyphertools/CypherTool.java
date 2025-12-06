package cyphertools;

import helpers.InputHelper;

public class CypherTool {

    private static final String[] BACON_TABLE = {
        "AAAAA", "AAAAB", "AAABA", "AAABB", "AABAA", "AABAB", "AABBA", "AABBB", // A, B, C, D, E, F, G, H
        "ABAAA", "ABAAB", "ABABA", "ABABB", "ABBAA", "ABBAB", "ABBBA", "ABBBB", // I, J, K, L, M, N, O, P
        "BAAAA", "BAAAB", "BAABA", "BAABB", "BABAA", "BABAB", "BABBA", "BABBB", // Q, R, S, T, U, V, W, X
        "BBAAA", "BBAAB"                                                        // Y, Z
    };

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
        String encrypted = "";

        // TO DO

        return encrypted;
    }

    public static String decryptBaconian(String s) {
        String decrypted = "";

        // TO DO

        return decrypted;
    }




    
}
