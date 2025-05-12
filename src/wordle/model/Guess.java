package wordle.model;

import wordle.view.Letters;

public class Guess {
    private Letters letterColours = new Letters();

    public Letters getLetterColoursDict() {
        return letterColours;
    }
}
