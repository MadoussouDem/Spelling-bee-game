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

    public void createABox(Graphics g, int height, int width){
        // create a box git 
    }

    public void setDisplayX(int x){
        this.displayX = x; 
    }

    public void setDisplayY(int y){
        this.displayX = y; 
    }

    public void setDisplayWidth(int width){
        this.displayX = width; 
    }

    public void setDisplayHeight(int height){
        this.displayX = height; 
    }

    public void setHoriSpacingSpacing(int spacing){
        this.horiSpacing = spacing; 
    }

    public void setVertiSpacing(int spacing){
        this.vertiSpacing = spacing; 
    }

} 




