package SimpleGame;

// Player has Attack strategies
// Player doesn't have a concrete implementation

import java.util.List;

public abstract class Player extends Character {
    private List<Attack> attacks;

    public Player(Position position) {
        super(position);
    }

    public void addAttack(Attack newAttack) {
        attacks.add(newAttack);
    }

    @Override
    protected void move() {

    }

    @Override
    protected void attack() {

    }

    // SUPERATTACK is a bad name
    // SUPERATTACK is unused
    private void SUPERATTACK() {

    }

    private void takeDamage() {

    }

    private void extraLife() {

    }
}
