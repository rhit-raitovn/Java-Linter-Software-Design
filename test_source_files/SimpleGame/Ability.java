package SimpleGame;

// Ability is a decorator for Player

import java.io.Serializable;

public abstract class Ability extends Player {
    private Player core;

    public Ability(Player core) {
        super(core.getPosition());
        this.core = core;
    }


}
