package spellingBee.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Guess {
    private String currentGuess = "";
    private final List<String> previousGuesses = new ArrayList<>();
    private Set<String> dictionary;
    private char centerLetter;
    private Set<Character> allowedLetters;

    // === Core Methods ===
    public void addLetter(char letter) {
        currentGuess += Character.toLowerCase(letter);
    }

    public void deleteLastLetter() {
        if (!currentGuess.isEmpty()) {
            currentGuess = currentGuess.substring(0, currentGuess.length() - 1);
        }
    }

    public boolean submitGuess() {
        if (currentGuess.isEmpty()) {
            return false;
        }

        String guess = currentGuess.toLowerCase();
        if (isValidSpellingBeeGuess(guess)) {
            previousGuesses.add(guess);
            currentGuess = "";
            return true;
        }
        return false;
    }

    // === Validation ===
    public boolean isValidSpellingBeeGuess(String word) {
        if (word == null || word.length() < 4){
            return false;
        }

        String lowerWord = word.toLowerCase();
        return lowerWord.contains(String.valueOf(centerLetter))
                && usesAllowedLetters(lowerWord)
                && inDictionary(lowerWord)
                && !previousGuesses.contains(lowerWord);
    }

    private boolean usesAllowedLetters(String word) {
        for (char c : word.toCharArray()) {
            if (!allowedLetters.contains(c)){
                return false;
            }
        }
        return true;
    }

    private boolean inDictionary(String word) {
        return dictionary != null && dictionary.contains(word);
    }

    // === Pangram Detection ===
    public boolean isPangram(String word) {
        String lowerWord = word.toLowerCase();
        return allowedLetters.stream().allMatch(c -> lowerWord.indexOf(c) >= 0);
    }

    // === Getters/Setters ===
    public String getCurrentGuess() {
        return currentGuess;
    }

    public List<String> getPreviousGuesses() {
        return new ArrayList<>(previousGuesses);
    }

    public void setDictionary(Set<String> dictionary) {
        this.dictionary = dictionary;
    }

    public void setCenterLetter(char centerLetter) {
        this.centerLetter = centerLetter;
    }

    public void setAllowedLetters(Set<Character> allowedLetters) {
        this.allowedLetters = allowedLetters;
    }

    public void reset() {
        currentGuess = "";
        previousGuesses.clear();
    }
}
