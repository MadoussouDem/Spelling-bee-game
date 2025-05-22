package spellingBee.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

/**
 * The SpellingBeeDictionary class manages the game's word dictionary,
 */
public class SpellingBeeDictionary {
    // Stores all valid words that meet game criterias
    private final Set<String> validWords;

    // Stores all words that are pangrams 
    private final List<String> pangrams;

    // The 7 letters selected for the current game
    private final List<Character> letters;

    // The center/required letter for the current game
    private Character centerLetter;

    /**
     * Constructs a new empty dictionary.
     */
    public SpellingBeeDictionary() {
        validWords = new HashSet<>();
        pangrams = new ArrayList<>();
        letters = new ArrayList<>();
    }

    /**
     * Loads words from a dictionary file and upload them to validWords and pangrams
     * lists.
     * 
     * @param filepath Path to the EnglishWords.text file 
     * @throws FileNotFoundException If the dictionary file cannot be found
     */
    public void loadDictionary(String filepath) throws FileNotFoundException {
        // Get the dictionary file from resources
        File dictionaryFile = new File(filepath);
        Scanner scanner = new Scanner(dictionaryFile);

        // Process each word in the dictionary
        while (scanner.hasNextLine()) {
            String word = scanner.nextLine().trim().toLowerCase();

            // Only include words that meet game requirements:
            // - At least 4 letters long
            // - No hyphens
            // - Starts with lowercase letter (no proper nouns)
            if (word.length() >= 4 &&
                    !word.contains("-") &&
                    Character.isLowerCase(word.charAt(0))) {

                validWords.add(word);

                // Check if this word is a pangram 
                Set<Character> uniqueLetters = new HashSet<>();
                for (char c : word.toCharArray()) {
                    uniqueLetters.add(c);
                }
                if (uniqueLetters.size() == 7) {
                    pangrams.add(word); // Add to pangram list
                }
            }
        }
        scanner.close();
    }

    /**
     * Randomly selects 7 letters for a new game from the pangrams list.
     * Also sets the center letter that must be used in all words.
     * 
     * @throws IllegalStateException If no pangrams exist in the dictionary
     */
    public void selectLetters() {
        if (pangrams.isEmpty()) {
            throw new IllegalStateException("No pangrams found in dictionary");
        }
        letters.clear(); // Clear previous letters

        // Choose a random pangram to get our 7 letters from
        String pangram = pangrams.get(new Random().nextInt(pangrams.size()));
        Set<Character> letterSet = new HashSet<>();

        // Extract exactly 7 unique letters from the pangram
        for (char c : pangram.toCharArray()) {
            letterSet.add(c);
            if (letterSet.size() == 7)
                break; // Stop when we have 7 letters
        }

        // Store the letters and randomly select one as the center letter
        letters.addAll(letterSet);
        centerLetter = new ArrayList<>(letterSet).get(new Random().nextInt(7));
    }

    /**
     * @return The center letter that must be used in all words
     */
    public char getCenterLetter() {
        if (centerLetter == null) {
            throw new IllegalStateException("Letters not selected. Call selectLetters() first.");
        }
        return centerLetter;
    }

    /**
     * Validates whether a word meets all game rules:
     * - Exists in our dictionary
     * - Uses only the current game letters
     * - Contains the center letter
     * 
     * @param word The word to validate
     * @return true if the word is valid, false otherwise
     */
    public boolean isValidWord(String word) {
        // Check if word exists in dictionary
        if (!validWords.contains(word.toLowerCase()))
            return false;

        boolean hasCenter = false;
        // Check each letter in the word
        for (char c : word.toCharArray()) {
            // Reject if uses letter not in current game set
            if (!letters.contains(c))
                return false;
            // Track if contains the required center letter
            if (c == centerLetter)
                hasCenter = true;
        }

        return hasCenter; // Must contain center letter
    }

    /**
     * @return The list of 7 letters for the current game
     */
    public List<Character> getLetters() {
        return letters;
    }

    /**
     * @return All pangrams found in the dictionary
     */
    public List<String> getPangrams() {
        return pangrams;
    }

    /**
     * @return All valid words in the dictionary
     */
    public Set<String> getValidWords() {
        return validWords;
    }
}
