package wordle.controller;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class WordleController {
    public static final int FRAME_WIDTH = 600; 
    public static final int FRAME_HEIGHT = 700; 


    public WordleController(){
        JFrame frame = new JFrame(); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 

        JPanel interactionRegion = createGuessPanel(); 
        frame.add(interactionRegion, BorderLayout.SOUTH); 

        // JPanel gridRegion = createGrid(); 
        // frame.add(gridRegion, BorderLayout.NORTH); 

        JPanel keyboard = createKeyboard(); 
        frame.add(keyboard, BorderLayout.CENTER);
      
        frame.setSize(600, 700);
        frame.setResizable(false);
        frame.setVisible(true);

    }   


    /**
     * Create a section in the final GUI for the user to enter in their guesses  
     * @return a jpanel of the guess section 
     */ 
    public JPanel createGuessPanel(){
        JPanel panelDownSouth = new JPanel(); 

        JLabel promptText = new JLabel("Your word"); 
        JTextField enteredGuess = new JTextField(20); 

        panelDownSouth.add(promptText); 
        panelDownSouth.add(enteredGuess); 
        return panelDownSouth; 
    }

    /**
     * Create a section in the final GUI for the grid 
     * @return a jpanel of the grid section 
     */ 
    public JPanel createGrid(){
        JPanel gridPanel = new JPanel(); 
        gridPanel.setBackground(Color.WHITE);

        Grid grid = new Grid(); 
        grid.setPreferredSize(new Dimension(FRAME_WIDTH, 340));

        gridPanel.add(grid); 

        return gridPanel; 
    }

    /**
     * Creat a section of the final GUI for the keyboard 
     * @return
     */
    public JPanel createKeyboard(){
        JPanel keyboardPanel = new JPanel(); 
        keyboardPanel.setBackground(Color.WHITE);

        Keyboard keyboard = new Keyboard(); 
        keyboard.setPreferredSize(new Dimension(FRAME_WIDTH, 400));

        System.out.println("Creating Keyboard with size: " + keyboard.getPreferredSize());
        keyboardPanel.add(keyboard); 
        
        return keyboardPanel; 
    }
    public static void main(String[] args){
        new WordleController(); 
    }
}
