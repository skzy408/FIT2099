package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Status;
import game.actions.AttackAction;
import game.behaviours.AttackBehaviour;
import game.behaviours.WanderBehaviour;

/**
 * A SuspiciousAstronaut (Among Us) in the game world.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class SuspiciousAstronaut extends Creature{

	/**
	 * The default display character of Suspicious Astronauts.
	 */
	private static final char DEFAULT_DISPLAY_CHAR = 'ඞ';

	/**
	 * The default name for Suspicious Astronauts.
	 */
	private static final String DEFAULT_NAME = "Among Us";

	/**
	 * The default starting hit points for Suspicious Astronauts.
	 */
	private static final int DEFAULT_STARTING_HIT_POINTS = 99;

	/**
	 * The default damage of the SuspiciousAstronaut's IntrinsicWeapon.
	 */
	private static final int DEFAULT_INTRINSIC_WEAPON_DAMAGE = Integer.MAX_VALUE;

	/**
	 * The default verb that describes the use of the SuspiciousAstronaut's intrinsic weapon.
	 */
	private static final String DEFAULT_INTRINSIC_WEAPON_VERB = "bonks";

	/**
	 * The default hit rate of SuspiciousAstronaut's Intrinsic Weapon.
	 */
	private static final int DEFAULT_INTRINSIC_WEAPON_HIT_RATE = 100;

	/**
	 * Constructor for a SuspiciousAstronaut.
	 */
	public SuspiciousAstronaut() {
		super(DEFAULT_NAME, DEFAULT_DISPLAY_CHAR, DEFAULT_STARTING_HIT_POINTS);
		addBehaviour(999, new WanderBehaviour());
		addBehaviour(1, new AttackBehaviour());
		this.addCapability(Status.HOSTILE_TO_INTERN);
	}

	/**
	 * Retrieves the customised (stronger) IntrinsicWeapon of the Suspicious Astronaut
	 * @return the IntrinsicWeapon of SuspiciousAstronaut
	 */
	@Override
	public IntrinsicWeapon getIntrinsicWeapon() {
		return new IntrinsicWeapon(DEFAULT_INTRINSIC_WEAPON_DAMAGE, DEFAULT_INTRINSIC_WEAPON_VERB, DEFAULT_INTRINSIC_WEAPON_HIT_RATE);
	}

	/**
	 * Determines the allowable actions for other actors on this SuspiciousAstronaut
	 * @param otherActor the actor that might perform the action on this SuspiciousAstronaut
	 * @param direction  the String direction from which the action is coming from
	 * @param map        the current GameMap
	 * @return a list of allowable actions against this SuspiciousAstronaut
	 */
	@Override
	public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
		ActionList actions = new ActionList();
		if(otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
			actions.add(new AttackAction(this, direction));
		}
		return actions;
	}
}
