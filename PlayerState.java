public class PlayerState {
    private int cash = 1000;

    public int getCash() {
        return cash;
    }

    public void addCash(int amount) {
        cash += amount;
    }

    public void subtractCash(int amount) {
        cash -= amount;
    }
}