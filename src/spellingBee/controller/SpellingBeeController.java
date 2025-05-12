package spellingBee.controller;

import java.util.Set;

import spellingBee.model.Guess; 
import spellingBee.view.SpellingBeeView;

public class SpellingBeeController {
    private final Guess guessModel;
    private final SpellingBeeView view;

    public SpellingBeeController(Guess model, SpellingBeeView view) {
        this.guessModel = model;
        this.view = view;
        initializeGame();
        setupEventHandlers();
    }

    private void initializeGame() {
        // Initialize with sample letters (replace with actual letter generation later)
        Set<Character> letters = Set.of('a', 'p', 'l', 'e', 'n', 'm', 'g');
        guessModel.setAllowedLetters(letters);
        guessModel.setCenterLetter('a');
        
        // Update UI with initial letters
        view.updateHoneycombLetters(letters, 'a');
        view.updateCurrentWord(""); // Initialize empty guess display
    }

    private void setupEventHandlers() {
        view.setDeleteHandler(() -> {
            guessModel.deleteLastLetter();
            view.updateCurrentWord(guessModel.getCurrentGuess());
        });

        view.setSubmitHandler(() -> {
            if (guessModel.submitGuess()) {
                handleValidGuess();
            } else {
                view.showError("Invalid word! Must use center letter and be 4+ letters.");
            }
        });
    }

    private void handleValidGuess() {
        // Get the last submitted word (it's now in previousGuesses)
        String lastGuess = guessModel.getPreviousGuesses().get(
            guessModel.getPreviousGuesses().size() - 1
        );
        
        // Update UI
        if (guessModel.isPangram(lastGuess)) {
            view.highlightPangram(lastGuess);
        } else {
            view.addFoundWord(lastGuess);
        }
        
        // Reset for next guess
        view.updateCurrentWord("");
    }

    // For keyboard input
    public void processLetterInput(char letter) {
        if (guessModel.getCurrentGuess().length() < 15) { // Reasonable length limit
            guessModel.addLetter(letter);
            view.updateCurrentWord(guessModel.getCurrentGuess());
        }
    }
}
