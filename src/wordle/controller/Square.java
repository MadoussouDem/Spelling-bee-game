/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Color;
import java.awt.Graphics;
// import java.util.ArrayList;
import javax.swing.JComponent;
import java.awt.Font;
import java.awt.FontMetrics; 


public class Square extends JComponent {
    private int SQUARE_X;
    private static final int SQUARE_Y = 10;
    private static final int SQUARE_WIDTH = 50;
    private static final int SQUARE_SPACING = 5;

    private static final Font GLOBAL_FONT = new Font("Arial", Font.BOLD, 20); 
    private Color[] squareColour = new Color[5]; 

    // private ArrayList<ArrayList<String>> listOfGuesses = new ArrayList<ArrayList<String>>(); 

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(int i = 0; i < 5; i++){
            squareColour[i] = Color.WHITE;  
        }

        drawNSquares(g, 6, 5);
        displayString(g, 2, "APRIL"); 
    }


    /**
     * create a row of squares
     * @param g the graphics object itself
     * @param num the number of squares I want to create 
     */
    private void drawNSquares(Graphics g, int column, int row){

        // create a row of column number of squares 
        for (int j = 0; j < column; j++){
            int offsetCol = j*(SQUARE_WIDTH + SQUARE_SPACING); 

            // repeat that for all rows 
            for (int i = 0; i < row; i++){
                int offsetRow = i*(SQUARE_WIDTH + SQUARE_SPACING); 
                g.setColor(squareColour[i]);
                g.fillRect(SQUARE_X + offsetRow, SQUARE_Y + offsetCol, SQUARE_WIDTH, SQUARE_WIDTH);
    
                g.setColor(Color.GRAY);
                g.drawRect(SQUARE_X + offsetRow, SQUARE_Y + offsetCol, SQUARE_WIDTH, SQUARE_WIDTH);
            }
        }
    }

    /**
     * Draw a String that is centered in each square 
     * @param guessTime the current number of guess, which correlates to the row number 
     * @param validGuess the guess that we want to be displayed in the grid 
     */
    private void displayString(Graphics g, int guessTime, String validGuess){
        // handle fonts 
        g.setFont(GLOBAL_FONT);
        FontMetrics metrics = g.getFontMetrics(GLOBAL_FONT);

        // Handle the y coordinate of the string so that it reflects the current number of guesses 
        int colOffset = (guessTime-1)*(SQUARE_WIDTH + SQUARE_SPACING) + (SQUARE_WIDTH - metrics.getHeight())/2 + metrics.getAscent(); 

        // Put each letter in the guess into each box 
        for (int index = 0; index < validGuess.length(); index++){
            String charString = String.valueOf(validGuess.charAt(index)); 
            int rowOffset = index*(SQUARE_WIDTH + SQUARE_SPACING) + (SQUARE_WIDTH - metrics.stringWidth(charString))/2  ; 

            g.drawString(charString, SQUARE_X + rowOffset, SQUARE_Y + colOffset);
        }
     }

    public void setAnchorX(int x){
        this.SQUARE_X = (x - (SQUARE_WIDTH*5 + SQUARE_SPACING*4))/2; 
    }


    public void displayColour(String[] colourArray){
        for (int i = 0; i < colourArray.length; i++){
            String currColour = colourArray[i]; 
            if (currColour.equals("green")){
                squareColour[i] = Color.GREEN; 
            }
            else if (currColour.equals("yellow")){
                squareColour[i] = Color.YELLOW; 
            }
            else if (currColour.equals("gray")){
                squareColour[i] = Color.GRAY; 
            }
        }
    }

}
