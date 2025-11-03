package SimpleGame;

// Character has a template method: takeTurn()

public abstract class Character {
    private Position position;

    public Character(Position position) {
        this.position = position;
    }

    public final void takeTurn() {
        move();
        attack();
    }

    public Position getPosition() {
        return position;
    }

    protected abstract void move();
    protected abstract void attack();
}
