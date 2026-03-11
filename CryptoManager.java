/*
 * Class: CMSC203 
 * Instructor:Ahmed Tarek
 * Description: This class provides encryption and decryption methods using
 * Vigenere Cipher, Playfair Cipher, and Caesar Cipher. It also checks whether
 * the input string is within the allowed ASCII character range.
 * Due: 03/11/2026
 * Platform/compiler: Eclipse/JDK
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: __Arbab Saghir________
*/

package application;
/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    private static final String ERROR_STRING =
            "The selected string is not in bounds, Try again.";
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
         //to be implemented by students
    	if (!isStringInBounds(plainText) || !isStringInBounds(key))
    		return ERROR_STRING;
    	String result = "";
    	for (int i = 0; i < plainText.length(); i++) {
    		char textChar = plainText.charAt(i);
    		char keyChar = key.charAt(i % key.length());
    		
    		int shift = keyChar - LOWER_RANGE;
    		int encrypted = textChar + shift;
    		while (encrypted > UPPER_RANGE)
    			encrypted -= RANGE;
    		result += (char) encrypted;
    	}
    	return result;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
         //to be implemented by students
    	if(!isStringInBounds(encryptedText))
    		return ERROR_STRING;
    	String result = "";
    	for (int i = 0; i < encryptedText.length(); i++) {
    		char encryptedChar = encryptedText.charAt(i);
    		char keyChar = key.charAt(i % key.length());
    		
    		int shift = keyChar - LOWER_RANGE;
    		int decrypted = encryptedChar - shift;
    		while (decrypted < LOWER_RANGE)
    			decrypted += RANGE;
        		
    		result += (char)decrypted;
    	}
    	return result;
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    public static String playfairEncryption(String plainText, String key) {
         //to be implemented by students
    	if (!isStringInBounds(plainText) || !isStringInBounds(key))
            return ERROR_STRING;

        char[][] matrix = buildPlayfairMatrix(key);
        
        String preparedText = preparePlayfairText(plainText);
        
        String result = "";

        for (int i = 0; i < preparedText.length(); i += 2) {
             char firstChar = preparedText.charAt(i);
            char secondChar = preparedText.charAt(i + 1);
            int[] firstPos = findPosition(matrix, firstChar);
            int[] secondPos = findPosition(matrix, secondChar);

            int row1 = firstPos[0];
            
            int col1 = firstPos[1];
            
            int row2 = secondPos[0];
            
            int col2 = secondPos[1];

            if (row1 == row2) {
                result += matrix[row1][(col1 + 1) % 8];
                
                result += matrix[row2][(col2 + 1) % 8];
            }
            else if (col1 == col2) {
            	
                result += matrix[(row1 + 1) % 8][col1];
                
                result += matrix[(row2 + 1) % 8][col2];
            }
            else {
                result += matrix[row1][col2];
                
                result += matrix[row2][col1];
            }
        }

        return result;
    }
    

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {
         //to be implemented by students
    	
    	if (!isStringInBounds(encryptedText) || !isStringInBounds(key))
    		
            return ERROR_STRING;

        if (encryptedText.length() % 2 != 0)
        	
            return ERROR_STRING;

        char[][] matrix = buildPlayfairMatrix(key);
        String result = "";

        for (int i = 0; i < encryptedText.length(); i += 2) {

            char firstChar = encryptedText.charAt(i);
            
            char secondChar = encryptedText.charAt(i + 1);

            int[] firstPos = findPosition(matrix, firstChar);
            
            int[] secondPos = findPosition(matrix, secondChar);

            int row1 = firstPos[0];
            int col1 = firstPos[1];
            
            int row2 = secondPos[0];
            
            int col2 = secondPos[1];

            if (row1 == row2) {
                result += matrix[row1][(col1 + 7) % 8];
                
                result += matrix[row2][(col2 + 7) % 8];
            }
            else if (col1 == col2) {
                result += matrix[(row1 + 7) % 8][col1];
                
                result += matrix[(row2 + 7) % 8][col2];
            }
            else {
                result += matrix[row1][col2];
                
                result += matrix[row2][col1];
            }
        }

        if (result.endsWith("X"))
        	
            result = result.substring(0, result.length() - 1);

        return result;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
	//to be implemented by students
    	
    	  if (!isStringInBounds(plainText))
    		  
    	        return ERROR_STRING;

    	    String result = "";

    	    for (int i = 0;  i < plainText.length(); i++) {
    	    	
    	        char currentChar  = plainText.charAt(i);
    	        
    	        int encrypted = currentChar + key;
    	        
    	        while (encrypted > UPPER_RANGE)
    	        	
    	            encrypted -= RANGE;

    	        while (encrypted < LOWER_RANGE)
    	        	
    	            encrypted  += RANGE;
    	        
    	        result += (char) encrypted;
    	    }
    	    return result;
    	}
    

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
	//to be implemented by students
    	
    	if (!isStringInBounds(encryptedText))
    		
            return ERROR_STRING;

        return caesarEncryption(encryptedText, -key);
    }

    private static String preparePlayfairText(String text) {
    	
        if (text.length() % 2 != 0)
            text += "X";
        
        return text;
    }

    private static char[][] buildPlayfairMatrix(String key) {
    	
    	  String temp = "";

    	    for (int i = 0; i < key.length(); i++) {
    	    	
    	        char ch = key.charAt(i);

    	        if (temp.indexOf(ch) == -1 && ALPHABET64.indexOf(ch) != -1) {
    	        	
    	            temp += ch;
    	        }
    	    }

    	    for (int i = 0; i < ALPHABET64.length(); i++) {
    	    	
    	        char ch = ALPHABET64.charAt(i);

    	        if (temp.indexOf(ch) == -1) {
    	        	
    	            temp += ch;
    	        }
    	    }

    	    char[][] matrix = new char[8][8];
    	    
    	    int index = 0;

    	    for (int r = 0; r < 8; r++) {
    	    	
    	        for (int c = 0; c < 8; c++) {
    	        	
    	            matrix[r][c] = temp.charAt(index);
    	            index++;
    	        }
    	    }

    	    return matrix;
    	}

    

    private static int[] findPosition(char[][] matrix, char target) {
    	
    	 for (int r = 0; r < 8; r++) {
    		 
    	        for (int c = 0; c < 8; c++) {

    	            if (matrix[r][c] == target) {
    	            	
    	                return new int[]{r, c};
    	            }
    	        }
    	    }

    	    return new int[]{-1, -1};
    	}
    }

  