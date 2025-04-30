package spellingBee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GuessTest {
    private Guess guess;
    private final Set<String> dictionary = Set.of("apple", "banana", "panel", "pane", "peel", "pangram");
    private final Set<Character> allowedLetters = Set.of('a', 'p', 'l', 'e', 'n', 'm', 'g');

    @BeforeEach
    void setUp() {
        guess = new Guess();
        guess.setDictionary(dictionary);
        guess.setCenterLetter('a');
        guess.setAllowedLetters(allowedLetters);
    }

    // --- Core Functionality Tests ---
    @Test
    void testValidWordSubmission() {
        buildGuess("apple");
        assertTrue(guess.submitGuess());
        assertEquals(List.of("apple"), guess.getPreviousGuesses());
        assertEquals("", guess.getCurrentGuess()); // Should reset after submission
    }

    @Test
    void testInvalidWordSubmission() {
        buildGuess("xyz"); // Not in dictionary
        assertFalse(guess.submitGuess());
        assertTrue(guess.getPreviousGuesses().isEmpty());
    }

    // --- Validation Rule Tests ---
    @Test
    void testMissingCenterLetter() {
        buildGuess("peel"); // No 'a'
        assertFalse(guess.isValidSpellingBeeGuess(guess.getCurrentGuess()));
    }

    @Test
    void testWordTooShort() {
        buildGuess("pane"); // 4 letters (minimum)
        assertTrue(guess.isValidSpellingBeeGuess(guess.getCurrentGuess()));
        
        buildGuess("pan"); // 3 letters
        assertFalse(guess.isValidSpellingBeeGuess(guess.getCurrentGuess()));
    }

    @Test
    void testDisallowedLetters() {
        buildGuess("apple"); // Valid
        assertTrue(guess.isValidSpellingBeeGuess(guess.getCurrentGuess()));
        
        buildGuess("banana"); // Contains 'b' (not allowed)
        assertFalse(guess.isValidSpellingBeeGuess(guess.getCurrentGuess()));
    }

    // --- Pangram Tests ---
    @Test
    void testPangramDetection() {
        assertTrue(guess.isPangram("pangram")); // Uses all letters
        assertFalse(guess.isPangram("apple"));   // Doesn't use all letters
    }

    // --- Edge Cases ---
    @Test
    void testEmptySubmission() {
        assertFalse(guess.submitGuess()); // No current guess
    }

    @Test
    void testDuplicateWord() {
        buildGuess("apple");
        guess.submitGuess();
        buildGuess("apple");
        assertFalse(guess.submitGuess()); // Duplicate
    }

    @Test
    void testCaseInsensitivity() {
        buildGuess("ApPlE"); // Mixed case
        assertTrue(guess.submitGuess());
        assertEquals(List.of("apple"), guess.getPreviousGuesses()); // Stored lowercase
    }

    // --- Helper Method ---
    private void buildGuess(String word) {
        guess.reset();
        for (char c : word.toCharArray()) {
            guess.addLetter(c);
        }
    }
}