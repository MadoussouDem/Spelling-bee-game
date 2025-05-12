/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.Font;

public class Keyboard extends Display {
    // setting dimensions 
    private static final int KEY_X = 5; 
    private static final int KEY_Y = 350; 
    private static final int KEY_WIDTH = 40;
    private static final int KEY_HEIGHT = 60;  
    private static final int KEY_SPACING = 5;
    private static final String[] firstRow = new String[] {"Q", "W", "E", "R", "T", "Y", "U", "I" , "O", "P" }; 
    private static final String[] secondRow = new String[] {"A", "S", "D", "F", "G", "H", "J", "K" , "L" }; 
    private static final String[] thirdRow = new String[] {"ENTER", "Z", "X", "C", "V", "B", "N", "M" , "CANCEL" };
    private static final Font KEYBOARD_FONT = new Font("Arial", Font.PLAIN,  14); 

    // setting up adjustable instance variables 
    private String[][] keyboard; 
    private Color[][] keyboardColor; 
    
    public Keyboard() {
        // TODO: DELETE LATER 
        setPreferredSize(new Dimension(600, 200));
        setOpaque(true);
        setVisible(true);
        
        // setting dimensions 
        super.setDisplayX(KEY_X);
        super.setDisplayY(KEY_Y);
        super.setDisplayWidth(KEY_WIDTH);
        super.setDisplayHeight(KEY_HEIGHT);
        super.setHoriSpacing(KEY_SPACING);
        super.setVertiSpacing(KEY_SPACING);
        
        // initialize keyboard array
        keyboard = new String[3][];
        keyboard[0] = firstRow;
        keyboard[1] = secondRow;
        keyboard[2] = thirdRow;
        
        // initialize keyboardColor 
        keyboardColor = new Color[3][];
        keyboardColor[0] = new Color[firstRow.length];
        keyboardColor[1] = new Color[secondRow.length];
        keyboardColor[2] = new Color[thirdRow.length];
        
        // initialize all colors on the keyboard to be offwhite at first 
        for (int i = 0; i < keyboard.length; i++) {
            for (int j = 0; j < keyboard[i].length; j++) {
                keyboardColor[i][j] = Color.decode("#D2D2D7");
            }
        }
        
        // set the arrays 
        super.setLettersGrid(keyboard);
        super.setColoursGrid(keyboardColor);
    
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
        for (int i = 0; i < latestValidGuess.length(); i++){
            String currentChar = String.valueOf(latestValidGuess.charAt(i));
            Color charColour = super.currentCharColours(currentChar); 
            
            int[] indexCharOnKeyboard = findIndex(currentChar); 

            // as long as the index of exists, insert the colour into the found index in keyboardColour
            if (indexCharOnKeyboard[0] == -1 &&indexCharOnKeyboard[1] == -1){
                keyboardColor[0][1] = charColour; 
            }
        }
        repaint(); 
    }

    /**
     * find the index in the keyboard that is associated with the character provided
     * @param character the character that we want to find the index of 
     * @return an array of numbers that correspond to the row and column of the character in keyboard
     */
    public int[] findIndex(String character){
        for (int i = 0; i < keyboard.length; i++){
            for (int j = 0; j < keyboard[i].length; j++){
                if (keyboard[i][j].equals(character)){
                    return new int[] {i, j}; 
                }
            }
        }
        System.out.println("Can't find character in keyboard");
        return new int[] {-1,-1}; 
    }
}
