import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * STANDALONE MINIGAME FILE: Number Guessing
 * Picks a random number from 1 to 100 and tells you Higher or Lower.
 *
 * HOW IT CONNECTS:
 * - Receives `SimpleState state` (same pattern as CoinFlipGame)
 * - Receives `Runnable onCashChanged` to notify SimpleHub when needed
 */
public class NumberGuessGame extends JDialog {

    private PlayerState state;
    private Runnable onCashChanged;
    private Random random = new Random();

    private int secretNumber;
    private int attempts;

    private JLabel feedbackLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
    private JLabel attemptsLabel = new JLabel("Attempts: 0", SwingConstants.CENTER);
    private JTextField guessField = new JTextField(6);
    private JButton guessBtn = new JButton("GUESS");
    private JButton newRoundBtn = new JButton("NEW NUMBER");

    public NumberGuessGame(JFrame parent, PlayerState state, Runnable onCashChanged) {
        super(parent, "Number Guessing", true);
        this.state = state;
        this.onCashChanged = onCashChanged;

        setSize(380, 240);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(24, 24, 30));

        // Top: Attempts counter
        attemptsLabel.setForeground(new Color(245, 158, 11));
        attemptsLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        attemptsLabel.setBorder(BorderFactory.createEmptyBorder(12, 10, 0, 10));
        add(attemptsLabel, BorderLayout.NORTH);

        // Center: Feedback + Input
        JPanel center = new JPanel(new GridLayout(2, 1, 6, 6));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        feedbackLabel.setForeground(Color.WHITE);
        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        inputRow.setOpaque(false);
        JLabel prompt = new JLabel("Your Guess:");
        prompt.setForeground(Color.LIGHT_GRAY);
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Pressing Enter submits the guess too
        guessField.addActionListener(e -> checkGuess());
        guessBtn.addActionListener(e -> checkGuess());

        inputRow.add(prompt);
        inputRow.add(guessField);
        inputRow.add(guessBtn);

        center.add(feedbackLabel);
        center.add(inputRow);
        add(center, BorderLayout.CENTER);

        // Bottom: New Number button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 16, 14, 16));
        newRoundBtn.addActionListener(e -> startNewRound());
        bottom.add(newRoundBtn);
        add(bottom, BorderLayout.SOUTH);

        startNewRound();
    }

    private void startNewRound() {
        secretNumber = random.nextInt(100) + 1; // 1 to 100
        attempts = 0;
        attemptsLabel.setText("Attempts: 0");
        feedbackLabel.setForeground(Color.WHITE);
        feedbackLabel.setText("Guess a number between 1 and 100");
        guessField.setText("");
        guessField.setEnabled(true);
        guessBtn.setEnabled(true);
        guessField.requestFocusInWindow();
    }

    private void checkGuess() {
        int guess;
        try {
            guess = Integer.parseInt(guessField.getText().trim());
        } catch (NumberFormatException ex) {
            feedbackLabel.setForeground(new Color(248, 113, 113));
            feedbackLabel.setText("Enter a valid number (1–100)!");
            return;
        }

        if (guess < 1 || guess > 100) {
            feedbackLabel.setForeground(new Color(248, 113, 113));
            feedbackLabel.setText("Number must be between 1 and 100!");
            return;
        }

        attempts++;
        attemptsLabel.setText("Attempts: " + attempts);
        guessField.setText("");
        guessField.requestFocusInWindow();

        if (guess < secretNumber) {
            feedbackLabel.setForeground(new Color(251, 191, 36));
            feedbackLabel.setText("HIGHER! (" + guess + " is too low)");
        } else if (guess > secretNumber) {
            feedbackLabel.setForeground(new Color(96, 165, 250));
            feedbackLabel.setText("LOWER! (" + guess + " is too high)");
        } else {
            feedbackLabel.setForeground(new Color(52, 211, 153));
            feedbackLabel.setText("CORRECT! It was " + secretNumber + "!");
            guessField.setEnabled(false);
            guessBtn.setEnabled(false);
            onCashChanged.run();
        }
    }
}