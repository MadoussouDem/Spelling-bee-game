package spellingBee.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Set;
import spellingBee.model.Guess;
import spellingBee.model.SpellingBeeDictionary;

public class SpellingBeeView extends JPanel {
    // Colors
    private static final Color BACKGROUND_COLOR = new Color(255, 253, 245); // Background color
    private static final Color CENTER_HEX_COLOR = new Color(255, 215, 0);// Center hexagon color (gold)
    private static final Color OUTER_HEX_COLOR = Color.decode("#e5e5e5");// Outer hexagon color (light grey)
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final Color ERROR_COLOR = new Color(200, 0, 0); // error message (red)
    private static final int HEX_SIZE = 40; // size of hexagon

    // Game components
    private final Guess guessModel; // The game model that handles word validation
    private final SpellingBeeDictionary dictionary; // The dictionary containing valid words and letters

    // UI components
    private final JLabel foundWordsLabel;
    private final JTextArea foundWordsArea;
    private final JLabel currentWordLabel;
    private final JLabel errorLabel;
    private final JPanel honeycombPanel;
    private final JTextArea wordInput;

    /**
     * Constructs the SpellingBeeView with game model and dictionary references.
     * 
     * @param dictionary The dictionary containing game letters and words
     * @param guessModel The game logic handler for word validation
     */
    public SpellingBeeView(SpellingBeeDictionary dictionary, Guess guessModel) {
        this.dictionary = dictionary;
        this.guessModel = guessModel;

        // Initialize UI with border layout
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create all UI components
        foundWordsLabel = new JLabel("You have found 0 words");
        foundWordsArea = new JTextArea(10, 15);
        currentWordLabel = new JLabel("Your word: ");
        errorLabel = new JLabel(" ");
        honeycombPanel = new HoneycombPanel(); // Custom panel for hexagon drawing
        wordInput = new JTextArea(1, 15);

        // Configure components, layout, and event handler
        setupComponents();
        layoutComponents();
        setupEventHandlers();
    }

    /**
     * Configures the visual properties of all UI components.
     */
    private void setupComponents() {
        // Configure components
        foundWordsLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // Configure found words text area
        foundWordsArea.setEditable(false); // read only
        foundWordsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        foundWordsArea.setBackground(BACKGROUND_COLOR);

        currentWordLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // configure error label
        errorLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        errorLabel.setForeground(ERROR_COLOR);

        // Configure word input field
        wordInput.setFont(new Font("Arial", Font.BOLD, 16));
        wordInput.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        wordInput.setBackground(Color.WHITE);
        wordInput.setLineWrap(true);

        // configure honeycomb panel
        honeycombPanel.setPreferredSize(new Dimension(250, 250));
        honeycombPanel.setBackground(BACKGROUND_COLOR);
    }

    /**
     * Arranges all components in the panel using appropriate layouts.
     */
    private void layoutComponents() {
        // Words panel (left)
        JPanel wordsPanel = new JPanel(new BorderLayout());
        wordsPanel.add(foundWordsLabel, BorderLayout.NORTH);
        wordsPanel.add(new JScrollPane(foundWordsArea), BorderLayout.CENTER);

        // Input panel (bottom)
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        JPanel inputRow = new JPanel(new BorderLayout(10, 10));

        // Add input component to input row
        inputRow.add(currentWordLabel, BorderLayout.WEST);
        inputRow.add(new JScrollPane(wordInput), BorderLayout.CENTER);

        // Add input row and error label to main input panel
        inputPanel.add(inputRow, BorderLayout.NORTH);
        inputPanel.add(errorLabel, BorderLayout.SOUTH);

        // Main layout
        add(wordsPanel, BorderLayout.EAST); // words list on right
        add(honeycombPanel, BorderLayout.CENTER); // honeycomb in center
        add(inputPanel, BorderLayout.SOUTH); // input at the bottom
    }

    /**
     * Sets up event handlers for user interactions.
     */
    private void setupEventHandlers() {
        // Handle Enter key press in word input
        wordInput.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    submitWord(wordInput.getText()); // submit current word
                    wordInput.setText("");// clear input field
                    e.consume(); // prevent newline
                }
            }
        });
    }

    /**
     * Custom panel that draws the honeycomb pattern of letters.
     */
    private class HoneycombPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            // Enable anti-aliasing for smoother shapes
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Center point of the panel
            Point center = new Point(getWidth() / 2, getHeight() / 2);

            // Draw center hexagon
            drawHexagon(g2d, center.x, center.y, CENTER_HEX_COLOR,
                    String.valueOf(dictionary.getCenterLetter()));

            // Draw outer hexagons
            double angle = Math.PI / 3; // 60 degrees between hexagons
            int radius = HEX_SIZE * 2 + 5; // Distance from center
            double startAngle = Math.PI / 6; // Start at 30 degrees

            int i = 0;
            for (char letter : dictionary.getLetters()) {
                if (letter != dictionary.getCenterLetter()) {
                    // Calculate position for each outer hexagon
                    int x = (int) (center.x + radius * Math.cos(startAngle + i * angle));
                    int y = (int) (center.y + radius * Math.sin(startAngle + i * angle));
                    drawHexagon(g2d, x, y, OUTER_HEX_COLOR, String.valueOf(letter));
                    i++;
                }
            }
        }
    }

     /**
     * Draws a hexagon at the specified position with given color and letter.
     * @param g2d The graphics context to draw with
     * @param x The x-coordinate of center
     * @param y The y-coordinate of center
     * @param color The fill color of the hexagon
     * @param letter The letter to display in the hexagon
     */
    private void drawHexagon(Graphics2D g2d, int x, int y, Color color, String letter) {
        Polygon hexagon = new Polygon();
        for (int i = 0; i < 6; i++) {
            double angle = 2 * Math.PI / 6 * i;
            hexagon.addPoint((int) (x + HEX_SIZE * Math.cos(angle)),
                    (int) (y + HEX_SIZE * Math.sin(angle)));
        }

        g2d.setColor(color);
        g2d.fill(hexagon);
        g2d.setColor(TEXT_COLOR);
        g2d.draw(hexagon);

        //Draw the letter centered in the hexagon
        String upperLetter = letter.toUpperCase();
        g2d.setFont(new Font("Arial", Font.BOLD, 30));

        //Calculate text position for perfect centering
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(upperLetter);
        g2d.drawString(upperLetter, x - textWidth / 2, y + (fm.getAscent() - fm.getDescent()) / 2);
    }

    /**
     * Displays an error message that automatically disappears after 3 seconds.
     * @param message The error message to display
     */
    public void showError(String message) {
        errorLabel.setText(message);
        new Timer(3000, e -> errorLabel.setText(" ")).start();//clear error after 3seconds
    }

    /**
     * Adds a found word to the list and updates the count.
     * @param word The valid word to add
     */
    public void addFoundWord(String word) {
        foundWordsArea.append(word + "\n");
        updateWordCount();
    }

    /**
     * Adds a pangram to the list with a star indicator and updates count.
     * @param word The pangram word to add
     */
    public void highlightPangram(String word) {
        foundWordsArea.append(word + " ★\n");
        updateWordCount();
    }

    /**
     * Updates the found words count label.
     */
    private void updateWordCount() {
        foundWordsLabel.setText("You have found " + (foundWordsArea.getLineCount() - 1) + " words");
    }

    /**
     * Handles word submission when user presses Enter.
     * @param word The word to validate and process
     */
    private void submitWord(String word) {
        word = word.trim().toLowerCase();
        errorLabel.setText(" ");

        guessModel.reset();
        for (char c : word.toCharArray()) {
            guessModel.addLetter(c);
        }

        if (guessModel.submitGuess()) {
            if (guessModel.isPangram(word)) {
                highlightPangram(word);
            } else {
                addFoundWord(word);
            }
        } else {
            showError("Invalid word! Must use center letter and be 4+ letters.");
        }
    }

    /**
     * Main method for testing the view independently.
     * @param args Command line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                SpellingBeeDictionary dictionary = new SpellingBeeDictionary();
                dictionary.loadDictionary("spellingBee/EnglishWordstext");
                dictionary.selectLetters();

                Guess guessModel = new Guess(dictionary);

                JFrame frame = new JFrame("Spelling Bee");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(new SpellingBeeView(dictionary, guessModel));
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error loading dictionary: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
