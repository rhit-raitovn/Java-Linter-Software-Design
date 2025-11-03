package SimpleGame;

public class WinRecord implements Record {
    private int numWins;

    @Override
    public void record(boolean win) {
        if (win) numWins++;
    }
}
