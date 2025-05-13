package spellingBee.controller;

import java.util.Set;
import spellingBee.model.Guess;
import spellingBee.view.SpellingBeeView;
import spellingBee.model.SpellingBeeDictionary;  // Fixed capitalization
import javax.swing.*;

public class SpellingBeeController {
    private final Guess guessModel;
    private final SpellingBeeView view;
    private final SpellingBeeDictionary dictionary;

    // Main constructor that initializes everything
    public SpellingBeeController() {
        try {
            // Initialize dictionary and select letters
            this.dictionary = new SpellingBeeDictionary(true, 4);
            this.dictionary.getPangrams();
            this.dictionary.selectLetters();
            
            // Create model with dictionary
            this.guessModel = new Guess(dictionary);
            
            // Create view
            this.view = new SpellingBeeView();
            
            // Setup the game
            initializeGame();
            setupEventHandlers();
            setupUI();
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize game", e);
        }
    }

    private void initializeGame() {
        // Get letters from dictionary
        Set<Character> letters = Set.copyOf(dictionary.getSelectedLetters());
        char centerLetter = dictionary.getCenterLetter();
        
        // Initialize model
        guessModel.setAllowedLetters(letters);
        guessModel.setCenterLetter(centerLetter);
        
        // Initialize view
        view.updateHoneycombLetters(letters, centerLetter);
        view.updateCurrentWord("");
    }

    private void setupEventHandlers() {
        // Delete handler
        view.setDeleteHandler(() -> {
            guessModel.deleteLastLetter();
            view.updateCurrentWord(guessModel.getCurrentGuess());
        });

        // Submit handler
        view.setSubmitHandler(() -> {
            if (guessModel.submitGuess()) {
                handleValidGuess();
            } else {
                view.showError("Invalid word! Must use center letter and be 4+ letters.");
            }
        });
    }

    private void setupUI() {
        JFrame frame = new JFrame("Spelling Bee");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleValidGuess() {
        String lastGuess = guessModel.getPreviousGuesses().get(
            guessModel.getPreviousGuesses().size() - 1
        );
        
        if (guessModel.isPangram(lastGuess)) {
            view.highlightPangram(lastGuess);
        } else {
            view.addFoundWord(lastGuess);
        }
        
        view.updateCurrentWord("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new SpellingBeeController();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                    "Error starting game: " + e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
