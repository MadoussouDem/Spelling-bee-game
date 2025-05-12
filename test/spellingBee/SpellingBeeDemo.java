package spellingBee;

import javax.swing.*;

import spellingBee.controller.SpellingBeeController;
import spellingBee.model.Guess;
import spellingBee.view.SpellingBeeView;

import java.util.Set;

public class SpellingBeeDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Spelling Bee");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Initialize components
        SpellingBeeView view = new SpellingBeeView();
        Guess model = new Guess();
        new SpellingBeeController(model, view);
        
        // Set test data (like your screenshot)
        view.updateHoneycombLetters(Set.of('p','i','d','x','n','e'), 'a');
        view.addFoundWord("appendix");
        view.addFoundWord("deepen");
        view.addFoundWord("index");
        view.highlightPangram("appendix");
        
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
