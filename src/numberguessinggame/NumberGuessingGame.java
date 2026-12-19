/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */
/*
 * Number Guessing Game: Lives & Hot-Cold Edition
 * A Java Swing GUI game for NetBeans IDE
 *
 * TWIST: Player gets 7 lives. Each wrong guess costs a life.
 *        A Hot-Cold temperature meter shows how close the guess is.
 *
 * Required Components Used:
 *   - JFrame         : Main application window
 *   - JButton        : Player interactions (Guess, Hint, Restart)
 *   - JLabel         : Displaying text, scores, game status, temperature
 *   - JOptionPane    : Pop-up messages (win, lose, restart prompts)
 */

package numberguessinggame;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGame extends JFrame {

    // ─── Game State ────────────────────────────────────────────────────────────
    private int secretNumber;
    private int livesRemaining;
    private int numberOfGuesses;
    private int totalScore;
    private boolean gameActive;
    private static final int MAX_LIVES = 7;
    private static final int MAX_NUMBER = 100;

    // ─── Swing Components ──────────────────────────────────────────────────────
    private JLabel titleLabel;
    private JLabel instructionLabel;
    private JLabel livesLabel;
    private JLabel scoreLabel;
    private JLabel feedbackLabel;
    private JLabel temperatureLabel;
    private JLabel tempIconLabel;
    private JLabel guessHistoryLabel;
    private JTextField guessField;
    private JButton guessButton;
    private JButton hintButton;
    private JButton restartButton;
    private JPanel tempMeterPanel;

    // ─── Colors & Fonts ────────────────────────────────────────────────────────
    private static final Color BG_COLOR       = new Color(15, 15, 35);
    private static final Color PANEL_COLOR    = new Color(25, 25, 55);
    private static final Color ACCENT_COLOR   = new Color(100, 149, 237);
    private static final Color SUCCESS_COLOR  = new Color(50, 205, 100);
    private static final Color DANGER_COLOR   = new Color(220, 50, 50);
    private static final Color TEXT_COLOR     = new Color(220, 220, 240);
    private static final Color MUTED_COLOR    = new Color(130, 130, 160);
    private static final Color GOLD_COLOR     = new Color(255, 200, 50);

    // Temperature colors
    private static final Color[] TEMP_COLORS = {
        new Color(100, 180, 255),  // Freezing – icy blue
        new Color(80,  160, 220),  // Cold     – blue
        new Color(80,  200, 160),  // Warm     – teal
        new Color(255, 160,  50),  // Hot      – orange
        new Color(255,  60,  60)   // Burning! – red
    };
    private static final String[] TEMP_LABELS = {
        "🧊 FREEZING", "❄️ COLD", "🌤️ WARM", "🔥 HOT", "🌋 BURNING!"
    };

    // ─── Constructor ───────────────────────────────────────────────────────────
    public NumberGuessingGame() {
        totalScore = 0;
        initComponents();
        startNewGame();
    }

    // ─── UI Setup ──────────────────────────────────────────────────────────────
    private void initComponents() {
        setTitle("Number Guessing Game: Lives & Hot-Cold Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 700);
        setMinimumSize(new Dimension(480, 620));
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BG_COLOR);
        setLayout(new BorderLayout(0, 0));

        // ── Header Panel ────────────────────────────────────────────────────────
        JPanel headerPanel = new JPanel(new GridLayout(3, 1, 0, 4));
        headerPanel.setBackground(BG_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 10, 20));

        titleLabel = new JLabel("🎯 NUMBER GUESSING GAME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(ACCENT_COLOR);
        headerPanel.add(titleLabel);

        JLabel subtitleLabel = new JLabel("Lives & Hot-Cold Edition", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 13));
        subtitleLabel.setForeground(MUTED_COLOR);
        headerPanel.add(subtitleLabel);

        instructionLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        instructionLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        instructionLabel.setForeground(TEXT_COLOR);
        headerPanel.add(instructionLabel);

        add(headerPanel, BorderLayout.NORTH);

        // ── Center Panel ────────────────────────────────────────────────────────
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setBorder(new EmptyBorder(0, 20, 10, 20));

        // Status row (lives + score)
        JPanel statusPanel = createCard();
        statusPanel.setLayout(new GridLayout(1, 2, 10, 0));

        livesLabel = new JLabel("❤️ Lives: 7", SwingConstants.CENTER);
        livesLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        livesLabel.setForeground(DANGER_COLOR);

        scoreLabel = new JLabel("⭐ Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        scoreLabel.setForeground(GOLD_COLOR);

        statusPanel.add(livesLabel);
        statusPanel.add(scoreLabel);
        addCardToCenter(centerPanel, statusPanel);

        // Temperature meter panel
        JPanel tempCard = createCard();
        tempCard.setLayout(new GridLayout(3, 1, 0, 4));

        JLabel tempTitle = new JLabel("🌡️ TEMPERATURE METER", SwingConstants.CENTER);
        tempTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        tempTitle.setForeground(MUTED_COLOR);
        tempCard.add(tempTitle);

        tempIconLabel = new JLabel("  Make your first guess!", SwingConstants.CENTER);
        tempIconLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        tempIconLabel.setForeground(TEXT_COLOR);
        tempCard.add(tempIconLabel);

        temperatureLabel = new JLabel("How close are you to the secret number?", SwingConstants.CENTER);
        temperatureLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        temperatureLabel.setForeground(MUTED_COLOR);
        tempCard.add(temperatureLabel);

        addCardToCenter(centerPanel, tempCard);

        // Feedback panel
        JPanel feedbackCard = createCard();
        feedbackLabel = new JLabel("Enter a number and press Guess!", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        feedbackLabel.setForeground(TEXT_COLOR);
        feedbackCard.add(feedbackLabel);
        addCardToCenter(centerPanel, feedbackCard);

        // Guess history
        JPanel historyCard = createCard();
        historyCard.setLayout(new GridLayout(2, 1, 0, 2));
        JLabel historyTitle = new JLabel("📋 Guess History", SwingConstants.CENTER);
        historyTitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        historyTitle.setForeground(MUTED_COLOR);
        guessHistoryLabel = new JLabel("No guesses yet", SwingConstants.CENTER);
        guessHistoryLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        guessHistoryLabel.setForeground(MUTED_COLOR);
        historyCard.add(historyTitle);
        historyCard.add(guessHistoryLabel);
        addCardToCenter(centerPanel, historyCard);

        add(centerPanel, BorderLayout.CENTER);

        // ── Bottom Input Panel ───────────────────────────────────────────────────
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(BG_COLOR);
        bottomPanel.setBorder(new EmptyBorder(5, 20, 20, 20));

        // Input row
        JPanel inputPanel = new JPanel(new BorderLayout(8, 0));
        inputPanel.setBackground(BG_COLOR);
        inputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        guessField = new JTextField();
        guessField.setFont(new Font("SansSerif", Font.BOLD, 16));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setBackground(PANEL_COLOR);
        guessField.setForeground(TEXT_COLOR);
        guessField.setCaretColor(ACCENT_COLOR);
        guessField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ACCENT_COLOR, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));

        guessButton = createStyledButton("GUESS", ACCENT_COLOR, Color.WHITE);
        guessButton.setPreferredSize(new Dimension(100, 44));

        inputPanel.add(guessField, BorderLayout.CENTER);
        inputPanel.add(guessButton, BorderLayout.EAST);
        bottomPanel.add(inputPanel);
        bottomPanel.add(Box.createVerticalStrut(10));

        // Hint + Restart buttons row
        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        actionPanel.setBackground(BG_COLOR);
        actionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        hintButton    = createStyledButton("💡 HINT  (costs 1 life)", new Color(70, 130, 80), Color.WHITE);
        restartButton = createStyledButton("🔄 RESTART", new Color(80, 50, 110), Color.WHITE);

        actionPanel.add(hintButton);
        actionPanel.add(restartButton);
        bottomPanel.add(actionPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        // ── Action Listeners ────────────────────────────────────────────────────
        ActionListener guessAction = e -> handleGuess();
        guessButton.addActionListener(guessAction);
        guessField.addActionListener(guessAction);   // Enter key also submits

        hintButton.addActionListener(e -> handleHint());

        restartButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to restart?\nYour current game progress will be lost.",
                "Restart Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                startNewGame();
            }
        });
    }

    // ─── Helper: create a dark rounded card panel ───────────────────────────────
    private JPanel createCard() {
        JPanel card = new JPanel(new GridLayout(1, 1));
        card.setBackground(PANEL_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(50, 50, 80), 1, true),
            new EmptyBorder(10, 14, 10, 14)
        ));
        return card;
    }

    private void addCardToCenter(JPanel parent, JPanel card) {
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height + 20));
        parent.add(card);
        parent.add(Box.createVerticalStrut(10));
    }

    // ─── Helper: create a styled button ────────────────────────────────────────
    private JButton createStyledButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        Color hoverColor = bg.brighter();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hoverColor); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
        return btn;
    }

    // ─── Game Logic ────────────────────────────────────────────────────────────
    private void startNewGame() {
        Random random = new Random();
        secretNumber    = random.nextInt(MAX_NUMBER) + 1;
        livesRemaining  = MAX_LIVES;
        numberOfGuesses = 0;
        gameActive      = true;

        guessField.setText("");
        guessField.setEnabled(true);
        guessButton.setEnabled(true);
        hintButton.setEnabled(true);
        guessField.requestFocus();

        livesLabel.setText("❤️ Lives: " + livesRemaining);
        livesLabel.setForeground(DANGER_COLOR);
        scoreLabel.setText("⭐ Score: " + totalScore);
        feedbackLabel.setText("Enter a number and press Guess!");
        feedbackLabel.setForeground(TEXT_COLOR);
        tempIconLabel.setText("  Make your first guess!");
        tempIconLabel.setForeground(TEXT_COLOR);
        temperatureLabel.setText("How close are you to the secret number?");
        temperatureLabel.setForeground(MUTED_COLOR);
        guessHistoryLabel.setText("No guesses yet");
    }

    private void handleGuess() {
        if (!gameActive) return;

        String input = guessField.getText().trim();

        if (input.isEmpty()) {
            feedbackLabel.setText("⚠️  Please enter a number!");
            feedbackLabel.setForeground(GOLD_COLOR);
            return;
        }

        int playerGuess;
        try {
            playerGuess = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            feedbackLabel.setText("⚠️  Please type a valid NUMBER!");
            feedbackLabel.setForeground(GOLD_COLOR);
            guessField.setText("");
            return;
        }

        if (playerGuess < 1 || playerGuess > MAX_NUMBER) {
            feedbackLabel.setText("⚠️  Number must be between 1 and 100!");
            feedbackLabel.setForeground(GOLD_COLOR);
            guessField.setText("");
            return;
        }

        numberOfGuesses++;
        int difference = Math.abs(playerGuess - secretNumber);
        updateTemperatureMeter(difference);
        updateGuessHistory(playerGuess);
        guessField.setText("");

        if (playerGuess == secretNumber) {
            // ── WIN ────────────────────────────────────────────────────────────
            int roundScore = calculateScore();
            totalScore += roundScore;

            feedbackLabel.setText("🎉  CORRECT!  The number was " + secretNumber + "!");
            feedbackLabel.setForeground(SUCCESS_COLOR);
            scoreLabel.setText("⭐ Score: " + totalScore);
            gameActive = false;
            guessField.setEnabled(false);
            guessButton.setEnabled(false);
            hintButton.setEnabled(false);

            String rating = getRating();
            String message =
                "🎉 You guessed it!\n\n" +
                "   Secret Number : " + secretNumber + "\n" +
                "   Guesses Used  : " + numberOfGuesses + "\n" +
                "   Lives Left    : " + livesRemaining + "\n" +
                "   Round Score   : +" + roundScore + " pts\n" +
                "   Total Score   : " + totalScore + " pts\n\n" +
                "   Rating: " + rating + "\n\n" +
                "Would you like to play again?";

            int choice = JOptionPane.showConfirmDialog(
                this, message, "🏆 You Win!", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) startNewGame();

        } else {
            // ── WRONG GUESS ────────────────────────────────────────────────────
            livesRemaining--;
            livesLabel.setText("❤️ Lives: " + livesRemaining);

            if (livesRemaining <= 2) livesLabel.setForeground(DANGER_COLOR);
            else if (livesRemaining <= 4) livesLabel.setForeground(GOLD_COLOR);

            if (playerGuess < secretNumber) {
                feedbackLabel.setText("⬆️  Too LOW!  Go higher.  (" + livesRemaining + " lives left)");
            } else {
                feedbackLabel.setText("⬇️  Too HIGH!  Go lower.  (" + livesRemaining + " lives left)");
            }
            feedbackLabel.setForeground(difference <= 10 ? new Color(255, 140, 0) : TEXT_COLOR);

            // ── GAME OVER ──────────────────────────────────────────────────────
            if (livesRemaining <= 0) {
                gameActive = false;
                guessField.setEnabled(false);
                guessButton.setEnabled(false);
                hintButton.setEnabled(false);
                livesLabel.setText("❤️ Lives: 0");
                feedbackLabel.setText("💀  Game Over!  The number was " + secretNumber);
                feedbackLabel.setForeground(DANGER_COLOR);

                String message =
                    "💀 Game Over!\n\n" +
                    "   The secret number was : " + secretNumber + "\n" +
                    "   Total Guesses Made    : " + numberOfGuesses + "\n" +
                    "   Total Score           : " + totalScore + " pts\n\n" +
                    "Would you like to try again?";

                int choice = JOptionPane.showConfirmDialog(
                    this, message, "💀 Game Over", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE
                );
                if (choice == JOptionPane.YES_OPTION) startNewGame();
            }
        }
    }

    private void handleHint() {
        if (!gameActive) return;
        if (livesRemaining <= 1) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ You only have " + livesRemaining + " life left!\nUsing a hint would end your game.",
                "Not Enough Lives",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        livesRemaining--;
        livesLabel.setText("❤️ Lives: " + livesRemaining);
        if (livesRemaining <= 2) livesLabel.setForeground(DANGER_COLOR);

        String hint;
        int r = new Random().nextInt(3);
        if (r == 0) {
            hint = secretNumber % 2 == 0 ? "The number is EVEN." : "The number is ODD.";
        } else if (r == 1) {
            int low  = ((secretNumber - 1) / 10) * 10 + 1;
            int high = low + 9;
            hint = "The number is between " + low + " and " + high + ".";
        } else {
            hint = secretNumber > 50 ? "The number is GREATER than 50." : "The number is 50 or LESS.";
        }

        JOptionPane.showMessageDialog(
            this,
            "💡 Hint (costs 1 life):\n\n   " + hint + "\n\nLives remaining: " + livesRemaining,
            "Hint",
            JOptionPane.INFORMATION_MESSAGE
        );
        feedbackLabel.setText("💡 Hint used! " + hint);
        feedbackLabel.setForeground(GOLD_COLOR);
    }

    // ─── Temperature Meter ─────────────────────────────────────────────────────
    private void updateTemperatureMeter(int difference) {
        int level;
        if      (difference > 40) level = 0; // Freezing
        else if (difference > 20) level = 1; // Cold
        else if (difference > 10) level = 2; // Warm
        else if (difference > 4)  level = 3; // Hot
        else                      level = 4; // Burning!

        Color  c = TEMP_COLORS[level];
        String s = TEMP_LABELS[level];

        tempIconLabel.setText(s);
        tempIconLabel.setForeground(c);

        String desc;
        switch (level) {
            case 0: desc = "Way off — keep searching!";        break;
            case 1: desc = "Still pretty far away.";           break;
            case 2: desc = "Getting closer, keep going!";      break;
            case 3: desc = "Very close! A little more!";       break;
            default: desc = "Almost there — you can feel it!"; break;
        }
        temperatureLabel.setText(desc);
        temperatureLabel.setForeground(c);
    }

    // ─── Guess History ─────────────────────────────────────────────────────────
    private java.util.List<Integer> guessList = new java.util.ArrayList<>();

    private void updateGuessHistory(int guess) {
        guessList.add(guess);
        int start = Math.max(0, guessList.size() - 8);
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < guessList.size(); i++) {
            if (i > start) sb.append("  →  ");
            sb.append(guessList.get(i));
        }
        if (guessList.size() > 8) sb.insert(0, "... ");
        guessHistoryLabel.setText(sb.toString());
    }

    // ─── Score Calculation ─────────────────────────────────────────────────────
    private int calculateScore() {
        int score = 1000 - (numberOfGuesses * 80) + (livesRemaining * 50);
        return Math.max(score, 50);
    }

    private String getRating() {
        if (numberOfGuesses <= 3) return "🌟 Mind Reader! Incredible!";
        if (numberOfGuesses <= 5) return "🔥 Amazing! Sharp instincts!";
        if (numberOfGuesses <= 7) return "👍 Great job! Well done!";
        return "✅ You got it! Keep practicing!";
    }

    // ─── Main Entry Point ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default
        }

        SwingUtilities.invokeLater(() -> {
            NumberGuessingGame game = new NumberGuessingGame();
            game.setVisible(true);
        });
    }
}