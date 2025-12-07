package cyphertools;

/**
 * This is the data class that stores input parameters.
 */
public class InputData {
    public String operation; // encrypt or decrypt
    public String cypher; // cypher method
    public String message; // message to crypt or to decrypt
    public boolean exit = false; // set to true to exit 
}
