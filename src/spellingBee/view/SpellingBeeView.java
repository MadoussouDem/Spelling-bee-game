package spellingBee.view;

import javax.swing.*;
import java.awt.*;
import java.util.Set;

public class SpellingBeeView extends JPanel {
    // Colors matching NYT style
    private static final Color BACKGROUND_COLOR = new Color(255, 253, 245);
    private static final Color CENTER_HEX_COLOR = new Color(255, 215, 0); // Gold
    private static final Color OUTER_HEX_COLOR = new Color(255, 255, 150); // Light yellow
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final int HEX_SIZE = 40;

    // Game state
    private char centerLetter;
    private Set<Character> outerLetters;
    private String currentWord = "";
    
    // UI components
    private JLabel foundWordsLabel;
    private JTextArea foundWordsArea;
    private JLabel currentWordLabel;
    private JPanel honeycombPanel;

    public SpellingBeeView() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Found words panel (left)
        JPanel wordsPanel = new JPanel(new BorderLayout());
        wordsPanel.setBackground(BACKGROUND_COLOR);
        
        foundWordsLabel = new JLabel("You have found 0 words");
        foundWordsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        foundWordsArea = new JTextArea(10, 15);
        foundWordsArea.setEditable(false);
        foundWordsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        foundWordsArea.setBackground(BACKGROUND_COLOR);
        
        wordsPanel.add(foundWordsLabel, BorderLayout.NORTH);
        wordsPanel.add(new JScrollPane(foundWordsArea), BorderLayout.CENTER);

        // Honeycomb panel (center)
        honeycombPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawHoneycomb((Graphics2D) g);
            }
        };
        honeycombPanel.setPreferredSize(new Dimension(250, 250));
        honeycombPanel.setBackground(BACKGROUND_COLOR);

        // Current word panel (bottom)
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBackground(BACKGROUND_COLOR);
        
        currentWordLabel = new JLabel("Your word: ");
        currentWordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JTextField wordDisplay = new JTextField(15);
        wordDisplay.setEditable(false);
        wordDisplay.setFont(new Font("Arial", Font.BOLD, 16));
        wordDisplay.setBorder(BorderFactory.createEmptyBorder());
        wordDisplay.setBackground(BACKGROUND_COLOR);
        
        inputPanel.add(currentWordLabel, BorderLayout.WEST);
        inputPanel.add(wordDisplay, BorderLayout.CENTER);

        // Main layout
        add(wordsPanel, BorderLayout.WEST);
        add(honeycombPanel, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
    }

    private void drawHoneycomb(Graphics2D g2d) {
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Point center = new Point(honeycombPanel.getWidth()/2, honeycombPanel.getHeight()/2);
        
        // Draw center hexagon
        drawHexagon(g2d, center.x, center.y, CENTER_HEX_COLOR, String.valueOf(centerLetter));
        
        // Draw outer hexagons (6 letters)
        double angle = Math.PI / 3; // 60 degrees between hexagons
        int radius = HEX_SIZE * 2;
        
        int i = 0;
        for (char letter : outerLetters) {
            int x = (int) (center.x + radius * Math.cos(i * angle));
            int y = (int) (center.y + radius * Math.sin(i * angle));
            drawHexagon(g2d, x, y, OUTER_HEX_COLOR, String.valueOf(letter));
            i++;
        }
    }

    private void drawHexagon(Graphics2D g2d, int x, int y, Color color, String letter) {
        Polygon hexagon = new Polygon();
        for (int i = 0; i < 6; i++) {
            double angle = 2 * Math.PI / 6 * i;
            hexagon.addPoint((int)(x + HEX_SIZE * Math.cos(angle)), 
                          (int)(y + HEX_SIZE * Math.sin(angle)));
        }
        
        g2d.setColor(color);
        g2d.fill(hexagon);
        g2d.setColor(TEXT_COLOR);
        g2d.draw(hexagon);
        
        // Center the letter
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(letter);
        int textHeight = fm.getAscent();
        g2d.drawString(letter, x - textWidth/2, y + textHeight/4);
    }

    // === Public Interface Methods ===
    public void updateHoneycombLetters(Set<Character> letters, char center) {
        this.outerLetters = letters;
        this.centerLetter = center;
        honeycombPanel.repaint();
    }

    public void updateCurrentWord(String word) {
        this.currentWord = word;
        ((JTextField)currentWordLabel.getParent().getComponent(1)).setText(word);
    }

    public void addFoundWord(String word) {
        foundWordsArea.append(word + "\n");
        foundWordsLabel.setText("You have found " + (foundWordsArea.getLineCount() - 1) + " words");
    }

    public void highlightPangram(String word) {
        foundWordsArea.append(word + " ★\n");
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid Word", JOptionPane.WARNING_MESSAGE);
    }

    // Test main method
    public static void main(String[] args) {
        JFrame frame = new JFrame("Spelling Bee");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        SpellingBeeView view = new SpellingBeeView();
        view.updateHoneycombLetters(Set.of('p', 'i', 'd', 'x', 'n', 'e'), 'a');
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
