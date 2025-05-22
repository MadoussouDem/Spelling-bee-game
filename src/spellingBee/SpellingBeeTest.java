package spellingBee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spellingBee.model.SpellingBeeDictionary;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SpellingBeeDictionaryTest {
    private SpellingBeeDictionary dictionary;
    private File testDictFile;

    @BeforeEach
    void setUp(Path tempDir) throws IOException {
        dictionary = new SpellingBeeDictionary();
        testDictFile = tempDir.resolve("test_dict.txt").toFile();
    }

    // Helper method to create test dictionary files
    private void createTestFile(String content) throws IOException {
        try (FileWriter writer = new FileWriter(testDictFile)) {
            writer.write(content);
        }
    }

    @Test
    void loadDictionary_EmptyFile_ThrowsException() throws IOException {
        createTestFile("");
        assertThrows(IllegalStateException.class, 
            () -> dictionary.loadDictionary(testDictFile.getAbsolutePath()));
    }

    @Test
    void loadDictionary_WithPangram_DetectsPangram() throws IOException {
        createTestFile("abcdefg\nabcd\n");
        dictionary.loadDictionary(testDictFile.getAbsolutePath());
        assertEquals(1, dictionary.getPangrams().size());
        assertTrue(dictionary.getPangrams().contains("abcdefg"));
    }

    @Test
    void selectLetters_Always_ContainsExactly7Letters() throws IOException {
        createTestFile("abcdefg\nhijklmn\nopqrstu\n");
        dictionary.loadDictionary(testDictFile.getAbsolutePath());
        dictionary.selectLetters();
        assertEquals(7, dictionary.getLetters().size());
    }

    @Test
    void isValidWord_ValidWord_ReturnsTrue() throws IOException {
        createTestFile("testing\n");
        dictionary.loadDictionary(testDictFile.getAbsolutePath());
        dictionary.getLetters().addAll(List.of('t','e','s','i','n','g','l'));
        dictionary.selectLetters();
        assertTrue(dictionary.isValidWord("testing"));
    }
}
