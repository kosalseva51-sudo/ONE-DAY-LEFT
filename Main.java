import java.awt.*;
import javax.swing.*;


public class Main extends JFrame {

    private PlayerState state = new PlayerState();
    private JLabel cashLabel = new JLabel("", SwingConstants.CENTER);

    public Main() {
        super("Minigame Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(24, 24, 30));

        // Top cash bar
        cashLabel.setForeground(new Color(52, 211, 153));
        cashLabel.setBorder(BorderFactory.createEmptyBorder(14, 10, 6, 10));
        add(cashLabel, BorderLayout.NORTH);

        // 2x2 Grid of minigame buttons
        JPanel grid = new JPanel(new GridLayout(2, 2, 12, 12));
        grid.setOpaque(false);


        // Coin flip button
        JButton coinFlipBtn = new JButton("Coin Flip");
        coinFlipBtn.addActionListener(e ->
            new CoinFlipGame(this, state, this::updateCashLabel).setVisible(true)
        );

        // Number Guessing Game
        JButton numberGuessBtn = new JButton("Gesst the number");
        numberGuessBtn.addActionListener(e ->
            new NumberGuessGame(this, state, this::updateCashLabel).setVisible(true)
        );
        JButton diceRollBtn = new JButton("Dice Rolling");
        JButton slotMachineBtn = new JButton("Slot Machine");

        grid.add(coinFlipBtn);
        grid.add(numberGuessBtn);
        grid.add(diceRollBtn);
        grid.add(slotMachineBtn);

        add(grid, BorderLayout.CENTER);
        updateCashLabel();
    }
    private void updateCashLabel() {
        cashLabel.setText("CASH: $" + state.getCash());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}