package spellingBee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import spellingBee.model.Guess;

import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class GuessTest {
    private Guess guess;
    private final Set<String> dictionary = Set.of("apple", "banana", "panel", "pane", "peel", "pangram");
    private final Set<Character> allowedLetters = Set.of('a', 'p', 'l', 'e', 'n', 'm', 'g');
    private final char centerLetter = 'a';

    @BeforeEach
    void setUp() {
        guess = new Guess();
        guess.setDictionary(dictionary);
        guess.setCenterLetter(centerLetter);
        guess.setAllowedLetters(allowedLetters);
        guess.reset();
    }

    // ======================
    // VALID GUESS TEST CASES
    // ======================
    
    @Test
    void validWordWithExactLength() {
        assertTrue(guess.isValidSpellingBeeGuess("pane")); // Exactly 4 letters
    }

    @Test
    void validLongerWord() {
        assertTrue(guess.isValidSpellingBeeGuess("apple")); // >4 letters
    }

    @Test
    void validPangramWord() {
        assertTrue(guess.isValidSpellingBeeGuess("pangram")); // Uses all letters
    }

    @Test
    void validWordWithMixedCase() {
        assertTrue(guess.isValidSpellingBeeGuess("ApPlE")); // Case insensitive
    }

    // ========================
    // INVALID GUESS TEST CASES
    // ========================

    @Test
    void nullWord() {
        assertFalse(guess.isValidSpellingBeeGuess(null));
    }

    @Test
    void emptyWord() {
        assertFalse(guess.isValidSpellingBeeGuess(""));
    }

    @Test
    void wordTooShort() {
        assertFalse(guess.isValidSpellingBeeGuess("pan")); // 3 letters
    }

    @Test
    void missingCenterLetter() {
        assertFalse(guess.isValidSpellingBeeGuess("peel")); // No 'a'
    }

    @Test
    void containsDisallowedLetters() {
        assertFalse(guess.isValidSpellingBeeGuess("banana")); // Contains 'b'
    }

    @Test
    void notInDictionary() {
        assertFalse(guess.isValidSpellingBeeGuess("apples")); // Not in dictionary
    }

    @Test
    void duplicateWord() {
        guess.submitGuess(); // Submit "apple" first
        assertFalse(guess.isValidSpellingBeeGuess("apple")); // Duplicate
    }

    @Test
    void nullDictionary() {
        guess.setDictionary(null);
        assertFalse(guess.isValidSpellingBeeGuess("apple"));
    }

    // ===================
    // PANGRAM TEST CASES
    // ===================
    
    @Test
    void isPangram() {
        assertTrue(guess.isPangram("pangram")); // Uses all letters
    }

    @Test
    void isNotPangram() {
        assertFalse(guess.isPangram("apple")); // Doesn't use all letters
    }

    @Test
    void pangramMixedCase() {
        assertTrue(guess.isPangram("PanGram")); // Case insensitive
    }

    // ========================
    // SUBMISSION TEST CASES
    // ========================
    
    @Test
    void successfulSubmission() {
        assertTrue(guess.submitGuess("apple"));
        assertEquals(List.of("apple"), guess.getPreviousGuesses());
    }

    @Test
    void failedSubmission() {
        assertFalse(guess.submitGuess("xyz"));
        assertTrue(guess.getPreviousGuesses().isEmpty());
    }

    // Helper method to test submissions
    private boolean submitGuess(String word) {
        guess.reset();
        for (char c : word.toCharArray()) {
            guess.addLetter(c);
        }
        return guess.submitGuess();
    }
}
