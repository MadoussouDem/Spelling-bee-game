/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Color;
import java.awt.Graphics;
import wordle.view.Letters; 

public class Grid extends Display {
    // setting dimensions 
    private static final int SQUARE_X = 162; 
    private static final int SQUARE_Y = 10; 
    private static final int SQUARE_WIDTH = 50; 
    private static final int SQUARE_SPACING = 5;

    
    // setting up adjustable instance variables 
    private String[][] pastGuesses = new String[6][5]; 
    private Color[][] colorgrid = new Color[6][5]; 

    public Grid(){
        super.setDisplayX(SQUARE_X);
        super.setDisplayY(SQUARE_Y);
        super.setDisplayWidth(SQUARE_WIDTH);
        super.setDisplayHeight(SQUARE_WIDTH);
        super.setHoriSpacing(SQUARE_SPACING);
        super.setVertiSpacing(SQUARE_SPACING);
        super.setLettersGrid(pastGuesses); 
        super.setColoursGrid(colorgrid);
        
        // initialise the color grid to be all white and the pastGuesses to be all empty strings 
        for (int i = 0; i < pastGuesses.length; i++) {
            for (int j = 0; j < pastGuesses[0].length; j++) {
                pastGuesses[i][j] = "";
                colorgrid[i][j] = Color.WHITE;
        }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    } 

}
