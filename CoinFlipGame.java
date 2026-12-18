import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class CoinFlipGame extends JDialog {

    private final PlayerState state;
    private final Runnable onCashChanged;
    private final Random random = new Random();

    public CoinFlipGame(JFrame parent, PlayerState state, Runnable onCashChanged) {
        super(parent, "Coin asghxagdhgxhghasd (50/50)", true);
        this.state = state;
        this.onCashChanged = onCashChanged;

        setSize(360, 220);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(65, 24, 30));

        // Bet input
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        top.setOpaque(false);
        JLabel betText = new JLabel("Bet: $");
        betText.setForeground(Color.WHITE);
        JTextField betField = new JTextField("10", 6);
        top.add(betText);
        top.add(betField);

        // Result label
        JLabel resultLabel = new JLabel("Pick Heads or Tails", SwingConstants.CENTER);
        resultLabel.setForeground(Color.WHITE);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Heads & Tails buttons
        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));

        JButton headsBtn = new JButton("HEADS");
        JButton tailsBtn = new JButton("TAILS");

        headsBtn.addActionListener(e -> playFlip("HEADS", betField, resultLabel));
        tailsBtn.addActionListener(e -> playFlip("TAILS", betField, resultLabel));

        buttons.add(headsBtn);
        buttons.add(tailsBtn);

        add(top, BorderLayout.NORTH);
        add(resultLabel, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private void playFlip(String guess, JTextField betField, JLabel resultLabel) {
        int bet;
        try {
            bet = Integer.parseInt(betField.getText().trim());
        } catch (NumberFormatException ex) {
            resultLabel.setText("Enter a valid number!");
            return;
        }

        if (bet <= 0 || bet > state.getCash()) {
            resultLabel.setText("Bet must be between $1 and $" + state.getCash());
            return;
        }

        // Pure 50/50 flip
        String flipResult = random.nextBoolean() ? "HEADS" : "TAILS";

        if (guess.equals(flipResult)) {
            state.addCash(bet);
            resultLabel.setForeground(new Color(52, 211, 153));
            resultLabel.setText(flipResult + "! You won +$" + bet);
        } else {
            state.subtractCash(bet);
            resultLabel.setForeground(new Color(248, 113, 113));
            resultLabel.setText(flipResult + "! You lost -$" + bet);
        }

        // Notify SimpleHub to update the top cash label
        onCashChanged.run();
    }
}