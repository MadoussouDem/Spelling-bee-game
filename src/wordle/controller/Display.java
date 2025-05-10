/**
 * source attributions: 
 * https://stackoverflow.com/questions/27706197/how-can-i-center-graphics-drawstring-in-java
 * @author Thu Ngo 
 */
package wordle.controller;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import javax.swing.JComponent;

public class Display extends JComponent {
    private int displayX;
    private int displayY;
    private int displayWidth;
    private int displayHeight; 
    private int horiSpacing;
    private int vertiSpacing; 

    private static final Font GLOBAL_FONT = new Font("Arial", Font.BOLD, 20); 

    // private ArrayList<ArrayList<String>> listOfGuesses = new ArrayList<ArrayList<String>>(); 

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    } 

    /**
     * create a row of n boxes of specific height, width, and starting location 
     * @param n the number of boxes in that row 
     * @param g the graphics object 
     * @param height how tall the box is 
     * @param width how wide the box is 
     * @param x the starting location's x coordinate 
     * @param y the starting location's y coordinate 
     */
    public void createARowOfBoxes(Graphics g, int n){
        
        for (int i = 0; i < n; i++){
            int offsetRow = i*(displayWidth + horiSpacing);  
            g.fillRect(displayX + offsetRow, displayY, displayHeight, displayWidth);


        }
    }


    /**
     * write an array of characters into a given row q
     * given a string, write it over a grid's specific row and centers it 
     * @param g the display's interface 
     * @param characters the characters that we want to display on that row 
     * @param row 
     */
    public void displayCharacters(Graphics g, String[] characters, int row){
        g.setFont(GLOBAL_FONT);
        FontMetrics metrics = g.getFontMetrics(GLOBAL_FONT);

        // Handle the y coordinate of the string so that it reflects the current number of guesses 
        int colOffset = (row-1)*(displayHeight + vertiSpacing) + (displayHeight - metrics.getHeight())/2 + metrics.getAscent(); 

        // Put each letter in the guess into each box 
        for (int index = 0; index < characters.length; index++){
            int rowOffset = index*(displayWidth + horiSpacing) + (displayWidth - metrics.stringWidth(characters[index]))/2  ; 

            g.drawString(characters[index], displayX + rowOffset, displayY + colOffset);
        }
     }

    /**
     * display a specified set of letters on top of the box created along with colours 
     * called everytime a guess is made 
     * @param g the current display i.e. Keyboard or the grid 
     * @param colors the corresponding colours per letters that we want to display on that row 
     * 
     * 
     * TODO:  save things in the 2d array 
     * update letter -> update colours 
     * repaint 
     * update both letters n colours 
     */
    public void updateColours(String[] colors){
        Color[] listOfColors = processColors(colors); 

        for (Color color : listOfColors) {
            if (color.equals("green")) {
                g.setColor(Color.GREEN); 
                createARowOfBoxes(g, colors.length); 
                        }
        }
    }
    

    /**
     * set the display's starting X coordinate 
     * @param x
     */
    public void setDisplayX(int x){
        this.displayX = x; 
    }

    public int getDisplayX(){
        return this.displayX; 
    }

    public void setDisplayY(int y){
        this.displayX = y; 
    }

    public int getDisplayY(){
        return this.displayY; 
    }

    public void setDisplayWidth(int width){
        this.displayX = width; 
    }

    public int getDisplayWidth(){
        return this.displayY; 
    }

    public void setDisplayHeight(int height){
        this.displayX = height; 
    }

    public int getDisplayHeight(){
        return this.displayX; 
    }

    public void setHoriSpacing(int spacing){
        this.horiSpacing = spacing; 
    }

    public int getHoriSpacing(){
        return this.horiSpacing; 
    }

    public void setVertiSpacing(int spacing){
        this.vertiSpacing = spacing; 
    }

    public int getVertiSpacing(){
        return this.vertiSpacing; 
    }

} 




