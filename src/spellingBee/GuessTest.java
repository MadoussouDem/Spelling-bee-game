package spellingBee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spellingBee.model.Guess;
import spellingBee.model.SpellingBeeDictionary;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GuessTest {
    private Guess guess;
    private SpellingBeeDictionary testDictionary;
    private Set<Character> testLetters;

    @BeforeEach
    void setUp() {
        // Create a real dictionary with test data
        testDictionary = new SpellingBeeDictionary() {
            @Override
            public boolean isValidWord(String word) {
                // Manual stub - only these words are "valid"
                return Set.of("test", "testing", "pangram").contains(word.toLowerCase());
            }
        };

        // Setup test letters
        testLetters = new HashSet<>(List.of('t','e','s','l','i','n','g'));
        
        // Manually set dictionary state
        try {
            var lettersField = SpellingBeeDictionary.class.getDeclaredField("letters");
            lettersField.setAccessible(true);
            lettersField.set(testDictionary, new ArrayList<>(testLetters));
            
            var centerField = SpellingBeeDictionary.class.getDeclaredField("centerLetter");
            centerField.setAccessible(true);
            centerField.set(testDictionary, 's');
        } catch (Exception e) {
            fail("Failed to setup test dictionary", e);
        }

        guess = new Guess(testDictionary);
    }

    @Test
    void submitGuess_ValidWord_AddsToPreviousGuesses() {
        // Build a valid word
        "test".chars().forEach(c -> guess.addLetter((char)c));
        
        assertTrue(guess.submitGuess());
        assertEquals(1, guess.getPreviousGuesses().size());
        assertEquals("test", guess.getPreviousGuesses().get(0));
    }

    @Test
    void isPangram_AllLettersUsed_ReturnsTrue() {
        // "testing" uses all test letters (t,e,s,t,i,n,g)
        assertTrue(guess.isPangram("testing"));
    }

    @Test
    void deleteLastLetter_RemovesLastCharacter() {
        guess.addLetter('a');
        guess.addLetter('b');
        assertEquals("ab", guess.getCurrentGuess());
        
        guess.deleteLastLetter();
        assertEquals("a", guess.getCurrentGuess());
    }

    @Test
    void isValidGuess_TooShortWord_ReturnsFalse() {
        guess.addLetter('t');
        guess.addLetter('e');
        guess.addLetter('s');
        assertFalse(guess.submitGuess()); // Needs 4+ letters
    }

    @Test
    void isValidGuess_MissingCenterLetter_ReturnsFalse() {
        // 'l' is not the center letter in our test data
        "line".chars().forEach(c -> guess.addLetter((char)c));
        assertFalse(guess.submitGuess());
    }

    @Test
    void reset_ClearsCurrentState() {
        guess.addLetter('t');
        guess.addLetter('e');
        guess.addLetter('s');
        guess.addLetter('t');
        guess.submitGuess();
        
        guess.reset();
        
        assertEquals("", guess.getCurrentGuess());
        assertTrue(guess.getPreviousGuesses().isEmpty());
    }

    // Manual test double for dictionary
    private static class TestDictionary extends SpellingBeeDictionary {
        @Override
        public boolean isValidWord(String word) {
            return word.length() >= 4; // Simple validation
        }
    }

    
}
