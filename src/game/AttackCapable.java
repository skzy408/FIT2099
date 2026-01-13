package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface that represents the capability of a class to affect or attack another actor when used by an actor.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public interface AttackCapable {
	/**
	 * Performs an attack on the target actor. Implements how the implemented class will attack the target when used by the actor.
	 *
	 * @param actor  the actor performing the attack
	 * @param target the target actor being attacked
	 * @param map    the current GameMap
	 * @return a String representing the result of the attack
	 */
	String performAttack(Actor actor, Actor target, GameMap map);
}
