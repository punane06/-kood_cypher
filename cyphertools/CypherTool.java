package cyphertools;

import helpers.InputHelper;

public class CypherTool {
    public static void main(String[] args) {

        // Testida Atbash-šifrit etteantud sõnaga "Great team"
        System.out.println(encryptAtbash("Great team"));
    }

    public static InputData getInput() {
        InputData data = new InputData();

        // Küsida kasutajalt tekst ja salvestada see InputData objekti
        System.out.print("Sisesta tekst krüpteerimiseks: ");

        return data;
    }

    // ============== ROT13 ==============

    public static String encryptRot13(String s) {
        String encrypted = "";

        // TO DO

        return encrypted;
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

        return encrypted + s;
    }

    public static String decryptAtbash(String s) {
        // Atbash is a symmetrical encryption method. Therefore decryption is done by
        // encrypting the string again.
        return encryptAtbash(s);
    }

    // ============== Baconian ==============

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
