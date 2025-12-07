package cyphertools;

//import helpers.InputHelper;

public class CypherTool {
    public static void main(String[] args) {
        // TO DO
        System.out.println(encryptRot13("Test - Helllo World"));
    }

    public static InputData getInput() {
        InputData data = new InputData();

        // TO DOyh

        return data;
    }


    // ==============  ROT13  ==============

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
