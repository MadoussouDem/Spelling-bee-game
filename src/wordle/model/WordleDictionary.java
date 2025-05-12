package wordle.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class WordleDictionary {
    private final Set<String> validWords;
    private String targetWord;

    public WordleDictionary() {
        validWords = new HashSet<>();
    }

    /**
     * load the dictionary and 
     * @param filePath
     * @throws FileNotFoundException
     */
    public void loadDictionary(String filePath) throws FileNotFoundException {
        File dictionaryFile = new File(filePath);
        Scanner scanner = new Scanner(dictionaryFile);

        while (scanner.hasNextLine()) {
            String word = scanner.nextLine().trim().toLowerCase();
            
            if (word.length() == 5 && 
                !word.contains("-") && 
                Character.isLowerCase(word.charAt(0))) {
                validWords.add(word);
            }
        }
        scanner.close();
    }

    public void selectTargetWord() {
        List<String> wordList = new ArrayList<>(validWords);
        targetWord = wordList.get(new Random().nextInt(wordList.size()));
    }

    public boolean isValidWord(String word) {
        return validWords.contains(word.toLowerCase());
    }

    public String getTargetWord() {
        return targetWord;
    }

    public Set<String> getValidWords() {
        return validWords;
    }
}