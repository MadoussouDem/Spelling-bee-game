/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import javax.swing.JComponent;

import wordle.view.Letters;

public class Display extends JComponent {
    private int displayX;
    private int displayY;
    private int displayWidth;
    private int displayHeight; 
    private int horiSpacing;
    private int vertiSpacing; 
    
    private String[][] lettersGrid;  
    private Color[][] coloursGrid; 

    private Font font ; 

    // Constructor to initialise instance variables 
    public Display() {
        // intialise lettersGrid and coloursGrid and set it to empty and white 
        this.lettersGrid = new String[1][1];
        this.coloursGrid = new Color[1][1];
        
        lettersGrid[0][0] = ""; 
        coloursGrid[0][0] = Color.WHITE; 

        
        // Default values
        this.displayX = 300;
        this.displayY = 10;
        this.displayWidth = 50;
        this.displayHeight = 50;
        this.horiSpacing = 5;
        this.vertiSpacing = 5;
        this.font()
    }

    /**
     * paint the graphical interface specified 
     */

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(GLOBAL_FONT);

        // Draw all rows of boxes
        for (int row = 0; row < lettersGrid.length; row++) {
            createARowOfBoxes(g, lettersGrid[row].length, row);
            displayCharacters(g, row);
        }

    } 

    /**
     * create a row of n boxes with starting location adjustable relative to other nearby rows 
     * colours adjustable 
     * @param g the graphics object 
     * @param numberOnRow the number of boxes in that row
     * @param rowNum the number of row that this row is located at relative to others 
     */
    public void createARowOfBoxes(Graphics g, int numberOnRow, int rowNum){

        int offsetCol = rowNum*(displayHeight + vertiSpacing); 

        for (int i = 0; i < numberOnRow; i++){
            int offsetRow = i*(displayWidth + horiSpacing); 
            // draw the filled boxes  
            g.setColor(coloursGrid[rowNum][i]);
            g.fillRect(displayX + offsetRow, displayY + offsetCol, displayHeight, displayWidth);

            // draw the outline fo the boxes 
            g.setColor(Color.GRAY);
            g.drawRect(displayX + offsetRow, displayY + offsetCol, displayHeight, displayWidth);
        }
    }

    /**
     * write an array of characters into a given row q
     * given a string, write it over a grid's specific row and centers it 
     * @param g the display's interface 
     * @param characters the characters that we want to display on that row 
     * @param row 
     */
    public void displayCharacters(Graphics g, int row) {
       
        FontMetrics metrics = g.getFontMetrics(GLOBAL_FONT);
        g.setColor(Color.BLACK); // Set text color

        // Calculate y-position for text (centered vertically in the box)
        int yPosition = row * (displayHeight + vertiSpacing) + displayY + (displayHeight + metrics.getAscent() - metrics.getDescent()) / 2; 
        
        // Draw each character in the row
        for (int col = 0; col < lettersGrid[row].length; col++) {
            String letter = lettersGrid[row][col];
            
            int xPosition = col * (displayWidth + horiSpacing) +  displayX +(displayWidth - metrics.stringWidth(letter)) / 2; 
                
            // Draw the letter
            g.drawString(letter, xPosition, yPosition);
            }
    }

    /**
     * update the 2d arrays of characters and colours so that it reflects the guesses
     * then request a repaint to reflect the changes 
     * @param latestValidGuess the latest valid guess from the Guess class from the model class 
     * update letter -> update colours 
     * repaint 
     * update both letters n colours 
     */

    public void updateCharNColour(String latestValidGuess){  // find the first empty row in the letterGrid 
        int row = findFirstEmptyRow(); 

        // if the next empty row is valid
        if (row!=-1 && row < lettersGrid.length){
            // for every character in the latest valid guess, put it into the 2d lettersgrid 
            // and update its associated colours in the 2d coloursgrid
            for (int i = 0; i < latestValidGuess.length(); i++) {
                String currentChar = String.valueOf(latestValidGuess.charAt(i));
                Color charColour = currentCharColours(currentChar); 

                lettersGrid[row][i] = currentChar; 
                coloursGrid[row][i] = charColour;
            }
        }
        repaint();
    } 

    /**
     * convert the string representation of a color's name in Color Class into  an actual Color object 
     * @param character the current character that we need to get the associated colour from 
     * @return
     */
    public Color currentCharColours(String character){
        Letters lettersColours = new Letters(); 
        // get the associated color from the Color class 
        String colourName = lettersColours.getLetColor(character); 

        Color colorObject;

        if (colourName.equals("yellow")){
            colorObject = Color.decode("#CDAF32"); 
        }
        else if (colourName.equals("green")){
            colorObject = Color.decode("#6AA762"); 
        }
        // default to grey otherwise
        else{
            colorObject = Color.decode("#78787D"); 
        }
        
        return colorObject; 
    }
    /**
     * find the first empty row which corresponds to the starting position of the next guess 
     * @return the index of the first empty row, defaults to -1 when no such rows found
     */
    public int findFirstEmptyRow(){
        for (int i = 0; i < lettersGrid.length; i++){
            if (lettersGrid[i][0].isEmpty()){
                return i;
            }
        }
        return -1; 
    }
    

    /**
     * set the display's starting X coordinate 
     * @param x the X coordinate that we want to set to 
     */
    public void setDisplayX(int x){
        this.displayX = x; 
    }

    /**
     * retrieve the X coordinate of a display object 
     * @return the X coordinate of a display object 
     */
    public int getDisplayX(){
        return this.displayX; 
    }

    /**
     * set the display's starting Y coordinate 
     * @param y the Y coordinate that we want to set to 
     */
    public void setDisplayY(int y){
        this.displayY = y; 
    }

    /**
     * retrieve the Y coordinate of a display object 
     * @return the Y coordinate of a display object 
     */
    public int getDisplayY(){
        return this.displayY; 
    }

    /**
     * set the display's width 
     * @param width the width that we want an object to have 
     */
    public void setDisplayWidth(int width){
        this.displayWidth = width; 
    }

    /**
     * retrieve the display Width of a display object 
     * @return the display Width of a display object 
     */
    public int getDisplayWidth(){
        return this.displayWidth; 
    }

     /**
     * set the display's height 
     * @param height the height that we want an object to have 
     */
    public void setDisplayHeight(int height){
        this.displayHeight = height; 
    }

    /**
     * retrieve the display height of a display object 
     * @return the display height of a display object 
     */
    public int getDisplayHeight(){
        return this.displayHeight; 
    }

    /**
     * set the display's horizontal spacing 
     * @param spacing the horizontal spacing between objects 
     */
    public void setHoriSpacing(int spacing){
        this.horiSpacing = spacing; 
    }

    /**
     * retrieve the display horizontal spacing between display objects
     * @return horizontal spacing between display objects 
     */
    public int getHoriSpacing(){
        return this.horiSpacing; 
    }

    /**
     * set the display's vertical spacing 
     * @param spacing the vertical spacing between objects 
     */
    public void setVertiSpacing(int spacing){
        this.vertiSpacing = spacing; 
    }

    /**
     * retrieve the display vertical spacing between display objects
     * @return vertical spacing between display objects 
     */
    public int getVertiSpacing(){
        return this.vertiSpacing; 
    }

    /**
     * set letters grid to coresponding child objects needs 
     */
    public void setLettersGrid(String[][] lettersGrid) {
        this.lettersGrid = lettersGrid;
    }

    /**
     * retrieve the current display objects' copy of letters grid 
     * @return lettersGrid 
     */
    public String[][] getLettersGrid(){
        return this.lettersGrid; 
    } 
    /**
     * set colours grid to corresponding child objects needs 
     */
    public void setColoursGrid(Color[][] coloursGrid) {
        this.coloursGrid = coloursGrid;
    }

    /**
     * retrieve the current display objects' copy of colours grid 
     * @return the color grid 
     */

    public Color[][] getColorsGrid(){
        return this.coloursGrid; 
    }


    public void setFont(Font font){
        this.GLOBAL_FONT = font; 
    }
} 




