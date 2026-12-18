import javax.swing.*;

public class RandKit extends JFrame {
    public RandKit() {
        super("RandKit");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 1000);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Coin Flip", new JPanel());
        tabs.addTab("Bruhh i try it lol", new JPanel());
        tabs.addTab("Dice Roll", new JPanel());
        add(tabs);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandKit().setVisible(true));
    }
}