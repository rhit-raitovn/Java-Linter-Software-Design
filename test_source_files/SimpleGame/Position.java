package SimpleGame;

// Position is a data class
// z is an unused field

public class Position {
    private int x;
    private int y;
    private int z;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
