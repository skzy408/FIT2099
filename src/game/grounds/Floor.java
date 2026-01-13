package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.Ability;

/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Woo Jun Jian
 *
 * @version 1.0.0
 */
public class Floor extends Ground {
    /**
     * Constructor for a floor ground with the default display character.
     */
    public Floor() {
        super('_');
    }

    /**
     * Returns true if an Actor has ability to enter the Floor.
     *
     * @param actor the Actor who might be moving
     * @return true if the Actor can enter this location
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return actor.hasCapability(Ability.ENTER_SPACESHIP);
    }
}
