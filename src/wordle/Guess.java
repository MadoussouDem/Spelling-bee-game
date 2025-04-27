package wordle;

import java.util.List;
import java.util.Set;

/**
 * Handles word validation, scoring, and guess tracking for both Spelling Bee and Wordle.
 * Shared methods are generic, while game-specific logic is separated.
 */
public class Guess {
    //Shared instance variables for both Wordle and spellingBee
    private String currentGuess;
    private List<String> previousGuesses;
    private Set<String> dictionary; // Shared dictionary for both games

    // Spelling Bee-specific fields
    private char centerLetter;
    private Set<Character> allowedLetters;

    // Wordle-specific fields
    private String targetWord;
    private int maxWordLength;

    // Shared Methods (Used by Both Games) 

    /** Sets the dictionary of valid words. */
    public void setDictionary(Set<String> dictionary) {
        this.dictionary = dictionary;
    }

    /** Clears the current guess and resets for a new round. */
    public void reset() {
        this.currentGuess = "";
        this.previousGuesses.clear();
    }

    /** Adds a letter to the current guess. */
    public void addLetter(char letter) {
        if (currentGuess.length() < maxWordLength) { // Wordle cap or Spelling Bee flexibility
            currentGuess += letter;
        }
    }

    /** Deletes the last letter entered. */
    public void deleteLastLetter() {
        if (!currentGuess.isEmpty()) {
            currentGuess = currentGuess.substring(0, currentGuess.length() - 1);
        }
    }

    /** Returns the current guess **/
    public String getCurrentGuess() {
        return currentGuess;
    }

    /** Returns all previous valid guesses. */
    public List<String> getPreviousGuesses() {
        return previousGuesses;
    }

    // === Spelling Bee-Specific Methods ===

    /** Sets the center letter (required for all words in Spelling Bee). */
    public void setCenterLetter(char centerLetter) {
        this.centerLetter = centerLetter;
    }

    /** Sets the allowed letters (7 letters in the honeycomb). */
    public void setAllowedLetters(Set<Character> allowedLetters) {
        this.allowedLetters = allowedLetters;
    }

    /** Validates a guess against Spelling Bee rules. */
    public boolean isValidSpellingBeeGuess(String word) {
        return word.length() >= 4 && 
               word.contains(String.valueOf(centerLetter)) && 
               dictionary.contains(word.toLowerCase()) &&
               word.chars().allMatch(c -> allowedLetters.contains((char) c));
    }

    /** Checks if the word is a pangram (uses all allowed letters). */
    public boolean isPangram(String word) {
        return allowedLetters.stream().allMatch(c -> word.indexOf(c) >= 0);
    }

    // === Wordle-Specific Methods ===

    /** Sets the target word (the hidden word to guess in Wordle). */
    public void setTargetWord(String targetWord) {
        this.targetWord = targetWord;
        this.maxWordLength = targetWord.length(); // e.g., 5 for Wordle
    }

    /** Validates a guess against Wordle rules. */
    public boolean isValidWordleGuess(String word) {
        return word.length() == maxWordLength && 
               dictionary.contains(word.toLowerCase());
    }

    /**
    You have to write a method that is attributing a color to each letter, considering if the letter is at the right place, exist in the 
    target word but is not at the right place, doesn't exist in the target word */

    // === Common Utility Methods ===

    /** We have to write a method that submits the current guess and adds it to previous guesses if valid. */
    
}
