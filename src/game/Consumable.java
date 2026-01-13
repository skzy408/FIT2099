package game;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface that represents the ability to be consumed.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public interface Consumable {
	/**
	 * Implements what happens when the implemented class is consumed by the actor.
	 *
	 * @param actor the actor consuming the item
	 * @return a String representing the result of the consumption
	 */
	public String consume(Actor actor);

}
