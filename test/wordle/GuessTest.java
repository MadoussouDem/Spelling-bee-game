package wordle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GuessTest {
    private Guess guess;
    private static final String TARGET_WORD = "CRANE";
    private static final String[] VALID_WORDS = {"CRANE", "SWIFT", "BLACK"};
    private static final String[] INVALID_WORDS = {"ABCDE", "SHORT", "LONGWORD", "12345"};

    @BeforeEach
    public void setUp() {
        guess = new Guess(TARGET_WORD, VALID_WORDS);
    }

    // --- Length Validation Tests ---
    @Test
    public void testValid5LetterWord() {
        assertTrue(guess.isValidWord("PLATE"));
    }

    @Test
    public void testRejectsShortWord() {
        assertFalse(guess.isValidWord("CAT"));
        assertEquals("Word must be 5 letters long", guess.getLastErrorMessage());
    }

    @Test
    public void testRejectsLongWord() {
        assertFalse(guess.isValidWord("BANANA"));
        assertEquals("Word must be 5 letters long", guess.getLastErrorMessage());
    }

    // --- Dictionary Validation Tests ---
    @Test
    public void testWordInDictionary() {
        assertTrue(guess.isValidWord("SWIFT"));
    }

    @Test
    public void testWordNotInDictionary() {
        assertFalse(guess.isValidWord("XYZPQ"));
        assertEquals("Not in word list", guess.getLastErrorMessage());
    }

    @Test
    public void testRejectsProperNouns() {
        assertFalse(guess.isValidWord("Paris"));
        assertEquals("Not in word list", guess.getLastErrorMessage());
    }

    // --- Letter Analysis Tests ---
    @Test
    public void testCorrectWord() {
        assertTrue(guess.isTargetWord("CRANE"));
    }

    @Test
    public void testAllLettersWrong() {
        guess.processGuess("SWIFT");
        Letter[] letters = guess.getLetters();
        for (Letter l : letters) {
            assertEquals(Letter.Color.DARK_GREY, l.getColor());
        }
    }

    @Test
    public void testPartialMatch() {
        guess.processGuess("PLATE"); // 'A' and 'E' correct but wrong positions
        Letter[] letters = guess.getLetters();
        
        // P L A T E
        // C R A N E
        assertEquals(Letter.Color.DARK_GREY, letters[0].getColor()); // P
        assertEquals(Letter.Color.DARK_GREY, letters[1].getColor()); // L
        assertEquals(Letter.Color.YELLOW, letters[2].getColor());    // A
        assertEquals(Letter.Color.DARK_GREY, letters[3].getColor()); // T
        assertEquals(Letter.Color.GREEN, letters[4].getColor());    // E
    }

    @Test
    public void testDuplicateLetters() {
        guess = new Guess("REBEL", VALID_WORDS);
        guess.processGuess("EERIE");
        
        Letter[] letters = guess.getLetters();
        // E E R I E
        // R E B E L
        assertEquals(Letter.Color.YELLOW, letters[0].getColor()); // E (1st)
        assertEquals(Letter.Color.GREEN, letters[1].getColor());  // E (2nd)
        assertEquals(Letter.Color.YELLOW, letters[2].getColor()); // R
        assertEquals(Letter.Color.DARK_GREY, letters[3].getColor()); // I
        assertEquals(Letter.Color.DARK_GREY, letters[4].getColor()); // E (3rd)
    }

    // --- Edge Cases ---
    @Test
    public void testEmptyInput() {
        assertFalse(guess.isValidWord(""));
        assertEquals("Word must be 5 letters long", guess.getLastErrorMessage());
    }

    @Test
    public void testNonAlphabeticInput() {
        assertFalse(guess.isValidWord("CR4NE"));
        assertEquals("Word must contain only letters", guess.getLastErrorMessage());
    }
}