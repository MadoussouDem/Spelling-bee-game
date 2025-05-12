package common;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

/**
 * A dictionary processor for word games of Wordle and Spelling Bee.
 * Manages word validation, target word selection. 
 */

public abstract class ProcessDictionary { 
    //file paths 
    private static final String COMMON_WORDS_PATH = "common_words.txt";
    private static final String FULL_DICTIONARY_PATH = "EnglishWords.txt";

    // Word storage
    private final Set<String> allEnglishWords;
    private final List<String> potentialPangrams;
    
    // Game-specific data
    private final List<Character> selectedLetters;
    private Character centerLetter;
    private String targetWord;
    private final Random random = new Random();

    /**  Constructors a new dictionary processor and initializes the data structures 
     * @param prioritizeCommonWords whether to lead common_words.txt
     * @param minWordLength Minimum word length to include
     * @throws FileNotFoundException if dictionary files are not found. 
    */
    public ProcessDictionary(boolean prioritizeCommonWords, int minWordLength) throws FileNotFoundException {
        allEnglishWords = new HashSet<>();
        potentialPangrams = new ArrayList<>();
        selectedLetters = new ArrayList<>();
        
        if (prioritizeCommonWords) {
            loadDictionary(COMMON_WORDS_PATH, minWordLength);
            loadDictionary(FULL_DICTIONARY_PATH, minWordLength); // Merge with full dictionary
        } else {
            loadDictionary(FULL_DICTIONARY_PATH, minWordLength);
        }
    }

    
    /**
     * Load and process the dictionary file
     * @param filePath to dictionary file 
     * @param minWordLength minimum word length included
     */
    private void loadDictionary(String filePath, int minWordLength) throws FileNotFoundException {
        File dictionaryFile = new File(filePath);
        if (!dictionaryFile.exists()) {
            throw new FileNotFoundException("Dictionary file not found: " + filePath);
        }

        try (Scanner scanner = new Scanner(dictionaryFile)) {
            while (scanner.hasNextLine()) {
                String word = scanner.nextLine().trim().toLowerCase();
                if (isValidDictionaryWord(word, minWordLength)) {
                    allEnglishWords.add(word);
                }
            }
        }
    }

    //Validation method
    private boolean isValidDictionaryWord(String word, int minLength) {
        if (word.length() < minLength) { 
            return false;
        }
        if (word.contains("-")) {
            return false;
        }
        if (word.contains(" ")) {
            return false;
        }
        if (!Character.isLowerCase(word.charAt(0))) {
            return false;
        }
        return word.matches("[a-z]+");
    }

    
    /**
     * select a random 5-letter target word For Wordle.
     */
    public void selectTargetWord() {
        List<String> fiveLetterWords = new ArrayList<>();
        for (String word : allEnglishWords) {
            if (word.length() == 5) {
                fiveLetterWords.add(word);
            }
        }
        
        if (fiveLetterWords.isEmpty()) {
            throw new IllegalStateException("No 5-letter words found in dictionary");
        }
        
        targetWord = fiveLetterWords.get(random.nextInt(fiveLetterWords.size()));
    }

    /**
     * For Spelling Bee: find all potential pangrams (words using all 7 letters)
     *  */
     
    public void findPangrams() {
        for (String word : allEnglishWords) {
            if (word.length() >= 7) {  // Pangrams must use all 7 letters
                Set<Character> uniqueLetters = new HashSet<>();
                for (char c : word.toCharArray()) {
                    uniqueLetters.add(c);
                }
                if (uniqueLetters.size() == 7) {
                    potentialPangrams.add(word);
                }
            }
        }
    }

    /**
     * Selects 7 random letters (including at least one pangram) for Spelling Bee
     * @throws IllegalStateException if no pangrams are found
     */
    public void selectLetters() {
        if (potentialPangrams.isEmpty()) {
            throw new IllegalStateException("No pangrams found in dictionary");
        }
        
        String pangram = potentialPangrams.get(random.nextInt(potentialPangrams.size()));
        Set<Character> letters = new HashSet<>();
        for (char c : pangram.toCharArray()) {
            letters.add(c);
            if (letters.size() == 7) {
                break;
            } 
        }
        
        selectedLetters.clear();
        selectedLetters.addAll(letters);
        centerLetter = selectedLetters.get(random.nextInt(selectedLetters.size()));
    }

    /**
     * Gets the target word for Wordle
     * @return the target word
     */
    public String getTargetWord() {
        return targetWord;
    }

    /**
     * Gets all valid English words in the dictionary
     * @return set of all words
     */
    public Set<String> getAllEnglishWords() {
        return allEnglishWords;
    }

    /**
     * Gets the selected letters for Spelling Bee
     * @return list of 7 characters
     */
    public List<Character> getSelectedLetters() {
        return selectedLetters;
    }

    /**
     * Gets the center letter for Spelling Bee
     * @return the center character
     */
    public Character getCenterLetter() {
        return centerLetter;
    }

    /**
     * Checks if a word exists in the dictionary
     * @param word the word to check
     * @return true if valid, false otherwise
     */
    public boolean isValidWord(String word) {
        return allEnglishWords.contains(word.toLowerCase());
    }
}
