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

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FXDriver extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		FXMainPane root = new FXMainPane();
		stage.setScene(new Scene(root, 600, 350));
		stage.setTitle("Cybersecurity Encryption and Decryption");
		stage.show();
	}
}
