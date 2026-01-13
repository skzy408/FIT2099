package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * * A class representing a wall.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Woo Jun Jian
 *
 * @version 1.1.0
 */
public class Wall extends Ground {

    /**
     * Constructor for a wall ground with the default display character.
     */
    public Wall() {
        super('#');
    }

    /**
     * Determines whether an Actor can enter the wall.
     *
     * @param actor the actor attempting to enter the wall
     * @return always returns false, as Actor can never enter a wall.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
