package spellingBee;

import java.util.Set;

/**
 * Handles user input and coordinates between the View (UI) and Model (Game Logic).
 */
public class SpellingBeeController {
    private final Guess guessModel;
    private final SpellingBeeView view;

    public SpellingBeeController(Guess guessModel, SpellingBeeView view) {
        this.guessModel = guessModel;
        this.view = view;
        setupEventHandlers();
        initializeGame();
    }

    // === Core Game Setup ===
    private void initializeGame() {
        // Initialize with sample letters (replace with actual generation logic)
        Set<Character> letters = Set.of('a', 'p', 'l', 'e', 'n', 'm', 'g');
        guessModel.setAllowedLetters(letters);
        guessModel.setCenterLetter('a');
        
        // Update UI
        view.updateHoneycombLetters(letters, 'a');
        view.setScore(0);
    }

    // === Event Handlers ===
    private void setupEventHandlers() {
        // Honeycomb letter clicks
        view.setLetterClickHandler(letter -> {
            guessModel.addLetter(letter);
            view.updateCurrentGuess(guessModel.getCurrentGuess());
        });

        // Delete button
        view.setDeleteHandler(() -> {
            guessModel.deleteLastLetter();
            view.updateCurrentGuess(guessModel.getCurrentGuess());
        });

        // Enter/Submit button
        view.setSubmitHandler(() -> {
            if (guessModel.submitGuess()) {
                handleValidGuess();
            } else {
                view.showError("Invalid word! Must use center letter and be 4+ letters.");
            }
        });

        // Shuffle button (rearranges non-center letters)
        view.setShuffleHandler(() -> {
            view.shuffleHoneycombLetters(); // UI-only shuffle for better UX
        });
    }

    // === Game Logic ===
    private void handleValidGuess() {
        String lastGuess = guessModel.getPreviousGuesses().getLast();
        
        // Update UI
        view.addFoundWord(lastGuess);
        view.setScore(calculateTotalScore());
        view.updateCurrentGuess(""); // Clear input
        
        // Special handling for pangrams
        if (guessModel.isPangram(lastGuess)) {
            view.highlightPangram(lastGuess);
        }
    }

    private int calculateTotalScore() {
        return guessModel.getPreviousGuesses().stream()
                .mapToInt(word -> word.length() == 4 ? 1 : word.length())
                .sum();
    }
}
