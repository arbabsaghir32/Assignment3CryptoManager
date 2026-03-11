package application;

import static org.junit.Assert.*;

import org.junit.Test;

public class CryptoManagerTestStudent {

    @Test
    
    public void testCaesarEncryption() {
    	
        String result = CryptoManager.caesarEncryption("HELLO", 3);
        
        assertEquals("KHOOR", result);
    }

    @Test
    public void testCaesarDecryption() {
    	
        String result = CryptoManager.caesarDecryption("KHOOR", 3);
        
        assertEquals("HELLO", result);
    }
}