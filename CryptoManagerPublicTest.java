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

import static org.junit.Assert.*;
import org.junit.Test;

public class CryptoManagerPublicTest {

    @Test
    public void testIsStringInBoundsTrue() {
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD"));
    }

    @Test
    public void testIsStringInBoundsFalse() {
        assertFalse(CryptoManager.isStringInBounds("hello"));
    }

    @Test
    public void testCaesarEncryptionDecryption() {
        String text = "HELLO";
        int key = 3;
        String encrypted = CryptoManager.caesarEncryption(text, key);
        String decrypted = CryptoManager.caesarDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    @Test
    public void testVigenereEncryptionDecryption() {
        String text = "TEST MESSAGE";
        String key = "KEY";
        String encrypted = CryptoManager.vigenereEncryption(text, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }

    @Test
    public void testPlayfairEncryptionDecryption_NoDuplicates() {
        String text = "JAVA FUN";
        String key = "CIPHER";

        assertEquals(text.toUpperCase(),
            CryptoManager.playfairDecryption(
                CryptoManager.playfairEncryption(text, key), key));
    }

}
