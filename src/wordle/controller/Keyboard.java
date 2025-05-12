/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;


public class Keyboard extends Display {
    // setting dimensions 
    private static final int KEY_X = 162; 
    private static final int KEY_Y = 350; 
    private static final int KEY_WIDTH = 30;
    private static final int KEY_HEIGHT = 30;  
    private static final int KEY_SPACING = 5;
    private static final String[] firstRow = new String[] {"Q", "W", "E", "R", "T", "Y", "U", "I" , "O", "P" }; 
    private static final String[] secondRow = new String[] {"A", "S", "D", "F", "G", "H", "J", "K" , "L" }; 
    private static final String[] thirdRow = new String[] {"ENTER", "Z", "X", "C", "V", "B", "N", "M" , "CANCEL" };
    
    // setting up adjustable instance variables 
    private String[][] keyboard; 
    private Color[][] keyboardColor; 
    
    public Keyboard() {
        // Set component properties first
        setPreferredSize(new Dimension(600, 200));
        setOpaque(true);
        setVisible(true);
        
        // Configure Display properties
        super.setDisplayX(KEY_X);
        super.setDisplayY(KEY_Y);
        super.setDisplayWidth(KEY_WIDTH);
        super.setDisplayHeight(KEY_HEIGHT);
        super.setHoriSpacing(KEY_SPACING);
        super.setVertiSpacing(KEY_SPACING);
        
        // Initialize the keyboard array
        keyboard = new String[3][];
        keyboard[0] = firstRow;
        keyboard[1] = secondRow;
        keyboard[2] = thirdRow;
        
        // Initialize keyboardColor with proper dimensions
        keyboardColor = new Color[3][];
        keyboardColor[0] = new Color[firstRow.length];
        keyboardColor[1] = new Color[secondRow.length];
        keyboardColor[2] = new Color[thirdRow.length];
        
        // Initialize all colors
        for (int i = 0; i < keyboard.length; i++) {
            for (int j = 0; j < keyboard[i].length; j++) {
                keyboardColor[i][j] = Color.decode("#D2D2D7");
            }
        }
        
        // Set the arrays in Display
        super.setLettersGrid(keyboard);
        super.setColoursGrid(keyboardColor);
        
        System.out.println("Keyboard initialized with size: " + getPreferredSize());
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

    }

    /**
     * given the latest valid guess, it updates the colors grid for the keyboard 
     * @param latestValidGuess the guess that should be processed 
     */
    @Override
    public void updateCharNColour(String latestValidGuess){
    // given a guess, 
    // iterate through each character in that guess (done)
    // find the associated color through Color class (done)
    // find the index that it is associated with in the keyboard grid 
    // update the color grid so that it reflects on that change 

    for (int i = 0; i < latestValidGuess.length(); i++){
        String currentChar = String.valueOf(latestValidGuess.charAt(i));
        Color charColour = super.currentCharColours(currentChar); 

    }
    repaint(); 
    }


}
