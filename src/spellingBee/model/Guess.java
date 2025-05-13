package spellingBee.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import spellingBee.model.SpellingBeeDictionary;

/**
 * The Guess class manages the current game state including:
 * - Tracking the current word being built
 * - Validating word submissions
 * - Maintaining history of previous guesses
 * - Detecting pangrams
 */
public class Guess {
    // The current word being constructed by the player
    private String currentGuess = "";

    // List of all previously submitted valid words
    private final List<String> previousGuesses = new ArrayList<>();

    // Reference to the game dictionary for validation
    private SpellingBeeDictionary dictionary;

    // The center/required letter for the current game
    private char centerLetter;

    // Set of all allowed letters for the current game
    private Set<Character> allowedLetters;

    /**
     * Constructs a new Guess instance tied to a game dictionary
     * 
     * @param dictionary The dictionary containing valid words and letters
     */
    public Guess(SpellingBeeDictionary dictionary) {
        this.dictionary = dictionary;
        this.centerLetter = dictionary.getCenterLetter();
        this.allowedLetters = Set.copyOf(dictionary.getLetters());
    }

    // ========== CORE GAMEPLAY METHODS ========== //

    /**
     * Adds a letter to the current word being built
     * 
     * @param letter The letter to add (automatically converted to lowercase)
     */
    public void addLetter(char letter) {
        currentGuess += Character.toLowerCase(letter);
    }

    /**
     * Removes the last letter from the current word
     */
    public void deleteLastLetter() {
        if (!currentGuess.isEmpty()) {
            currentGuess = currentGuess.substring(0, currentGuess.length() - 1);
        }
    }

    /**
     * Submits the current word for validation
     * 
     * @return true if the word is valid and accepted, false otherwise
     */
    public boolean submitGuess() {
        if (currentGuess.isEmpty()) {
            return false;
        }

        String guess = currentGuess.toLowerCase();
        if (isValidGuess(guess)) {
            previousGuesses.add(guess); // Add to history
            currentGuess = ""; // Reset current word
            return true;
        }
        return false;
    }

    // ========== VALIDATION METHODS ========== //

    /**
     * Validates a word against all game rules
     * 
     * @param word The word to validate
     * @return true if the word meets all requirements:
     *         - Minimum 4 letters
     *         - Contains center letter
     *         - Uses only allowed letters
     *         - Exists in dictionary
     *         - Not previously submitted
     */
    public boolean isValidGuess(String word) {
        // Basic validation
        if (word == null || word.length() < 4) {
            return false;
        }

        String lowerWord = word.toLowerCase();
        return lowerWord.contains(String.valueOf(centerLetter)) // Has center letter
                && usesAllowedLetters(lowerWord) // Only allowed letters
                && dictionary.isValidWord(lowerWord) // In dictionary
                && !previousGuesses.contains(lowerWord); // Not already guessed
    }

    /**
     * Checks if a word only uses letters from the allowed set
     * 
     * @param word The word to check
     * @return true if all letters are allowed, false otherwise
     */
    private boolean usesAllowedLetters(String word) {
        for (char c : word.toCharArray()) {
            if (!allowedLetters.contains(c)) {
                return false;
            }
        }
        return true;
    }

    // ========== PANGRAM DETECTION ========== //

    /**
     * Determines if a word is a pangram (uses all 7 letters)
     * 
     * @param word The word to check
     * @return true if the word contains all 7 game letters
     */
    public boolean isPangram(String word) {
        if (word == null)
            return false;
        String lowerWord = word.toLowerCase();

        // Collect unique letters from the word
        Set<Character> uniqueLetters = new HashSet<>();
        for (char c : lowerWord.toCharArray()) {
            uniqueLetters.add(c);
        }
        // Must contain exactly 7 unique letters
        return uniqueLetters.size() == 7;
    }

    // ========== GETTERS/SETTERS ========== //

    /**
     * @return The current word being built
     */
    public String getCurrentGuess() {
        return currentGuess;
    }

    /**
     * @return A copy of all previously submitted valid words
     */
    public List<String> getPreviousGuesses() {
        return new ArrayList<>(previousGuesses);
    }

    /**
     * Updates the set of allowed letters
     * 
     * @param allowedLetters The new set of allowed letters
     */
    public void setAllowedLetters(Set<Character> allowedLetters) {
        this.allowedLetters = Set.copyOf(allowedLetters);
    }

    /**
     * Updates the required center letter
     * 
     * @param centerLetter The new center letter
     */
    public void setCenterLetter(char centerLetter) {
        this.centerLetter = centerLetter;
    }

    /**
     * Synchronizes letters with the current dictionary state
     */
    public void updateFromDictionary() {
        this.centerLetter = dictionary.getCenterLetter();
        this.allowedLetters = Set.copyOf(dictionary.getLetters());
    }

    /**
     * Resets the game state while keeping dictionary reference
     */
    public void reset() {
        currentGuess = "";
        previousGuesses.clear();
    }
}
