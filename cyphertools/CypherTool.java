package cyphertools;

import helpers.InputHelper;

public class CypherTool {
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
