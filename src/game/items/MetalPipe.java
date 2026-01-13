package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.Ability;
import game.Sellable;
import game.Status;
import game.actions.AttackAction;
import game.AttackCapable;
import game.actions.SellAction;

import java.util.Random;

/**
 * A class that represents a metal pipe weapon item.
 *
 * Created by:
 * @author Woo Jun Jian
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.2
 */
public class MetalPipe extends WeaponItem implements AttackCapable, Sellable {

	/**
	 * An integer upper bound for the hit rate of MetalPipe
	 */
	public static final int HIT_RATE_UPPER_BOUND = 100;

	/**
	 * A random number generator.
	 */
	private final Random rand = new Random();

	/**
	 * An integer representing number of credits the MetalPipe can be sold at.
	 */
	private final int sellingCredits = 35;


	/**
	 * Constructor for the MetalPipe class with pre-defined name, display character, damage, verb and hit rate.
	 */
	public MetalPipe() {
		super("Metal Pipe", '!', 1, "bonks", 20);
	}

	/**
	 * List of allowable actions that the item allows its owner to do to other actor. Allows Actor to Attack the other actor.
	 *
	 * @param otherActor the other actor
	 * @param location the location of the other actor
	 * @return an ActionList of possible actions for the owner of the MetalPipe
	 */
	@Override
	public ActionList allowableActions(Actor otherActor, Location location){
		ActionList actions = new ActionList();
		if (!otherActor.hasCapability(Status.CANNOT_BE_ATTACKED)){
			actions.add(new AttackAction(otherActor, location.toString(), this));
		}
		if (otherActor.hasCapability(Ability.BUY_SCRAPS)){
			actions.add(new SellAction(this));
		}
		return actions;
	}

	/**
	 * Performs an attack action using the metal pipe against the target.
	 *
	 * @param actor  the actor performing the attack
	 * @param target the target actor being attacked
	 * @param map    the GameMap where the attack is taking place
	 * @return a String describing the result of the attack
	 */
	@Override
	public String performAttack(Actor actor, Actor target, GameMap map) {
		if (!(rand.nextInt(HIT_RATE_UPPER_BOUND) <= chanceToHit())) {
			return actor + " misses " + target + ".";
		}

		int damage = damage();
		String result = actor + " " + verb() + " " + target + " for " + damage + " damage.";
		target.hurt(damage);

		return result;
	}

	/**
	 * Performs the sell event associated with MetalPipe on the owner.
	 *
	 * @param actor the Actor that the sell event is performed on.
	 */
	@Override
	public void sellItem(Actor actor) {
		// remove item from player's inventory
		actor.removeItemFromInventory(this);

		actor.addBalance(sellingCredits);
	}

	/**
	 * Getter for selling credits of MetalPipe.
	 *
	 * @return String representing the sell event description.
	 */
	@Override
	public int getSellingCredits() {
		return sellingCredits;
	}
}
