/*
Hello professor Barbara, on line 21 of this file I have my path from my computer. If the code is not running on your computer it's 
probably because the path is not the same. So you have to change the path to the one in your computer.*/
package spellingBee.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.*;
import spellingBee.model.Guess;
import spellingBee.model.SpellingBeeDictionary;
import spellingBee.view.SpellingBeeView;

public class SpellingBeeController {
    private final Guess guessModel;
    private final SpellingBeeView view;
    private final SpellingBeeDictionary dictionary;

    public SpellingBeeController() {
        try {
            // Initialize core components
            this.dictionary = new SpellingBeeDictionary();
            this.dictionary.loadDictionary("C:/Users/madou/OneDrive/Desktop/cs225/spelling-bee-and-wordle-code-lat-baes/src/spellingBee/EnglishWords.txt"); // Explicit loading
            dictionary.selectLetters();
            this.guessModel = new Guess(dictionary);

            
            // Create view of the game
            this.view = new SpellingBeeView(dictionary, guessModel);
            view.updateCurrentWord("");

            // Initialize game 
            initializeGame();

            // Setup UI 
            setupUI();

        } catch (Exception e) {
            // Error reporting
            String errorDetails = "Error during initialization:\n" +
                    "Message: " + e.getMessage() + "\n" +
                    "Cause: " + (e.getCause() != null ? e.getCause().getMessage() : "Unknown");

            JOptionPane.showMessageDialog(null,
                    errorDetails,
                    "Initialization Error",
                    JOptionPane.ERROR_MESSAGE);

            // Print full stack trace for debugging
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize game", e);
        }
    }

    private void initializeGame() {
        // Letters selection
        dictionary.selectLetters(); // This now clears previous letters

        // Get the selected letters 
        List<Character> letters = dictionary.getLetters();
        char centerLetter = dictionary.getCenterLetter(); // Now throws exception if not set

        // Configure model
        guessModel.setAllowedLetters(new HashSet<>(letters));
        guessModel.setCenterLetter(centerLetter);

        // Update view
        view.updateHoneycombLetters(new HashSet<>(letters), centerLetter);
        view.updateCurrentWord("");

        // Reset game state
        guessModel.reset();
    }

    private void setupUI() {
        JFrame frame = new JFrame("Spelling Bee");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new SpellingBeeController();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Critical error: " + e.getMessage(),
                        "Startup Failure",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}
