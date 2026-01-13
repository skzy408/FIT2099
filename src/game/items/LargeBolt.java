package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Sellable;
import game.actions.SellAction;

/**
 * A class that represents the large bolt item.
 *
 * Created by:
 * @author Woo Jun Jian
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.1
 */
public class LargeBolt extends Item implements Sellable {

	/**
	 * An integer representing number of credits the LargeBolt can be sold at.
	 */
	private final int sellingCredits = 25;


	/***
	 * Constructor for LargeBolt with the pre-defined name, display character, and portability.
	 */
	public LargeBolt() {
		super("Large Bolt", '+', true);
	}


	/**
	 * Determines the allowable actions that can be performed on another actor
	 * when an actor has a Large Bolt in their inventory.
	 *
	 * @param otherActor the other actor
	 * @param location the location of the other actor
	 * @return an ActionList of possible actions for the owner of the LargeBolt
	 */
	public ActionList allowableActions(Actor otherActor, Location location){
		ActionList actions = new ActionList();
		if (otherActor.hasCapability(Ability.BUY_SCRAPS)){
			actions.add(new SellAction(this));
			return actions;
		}
		return actions;
	}

	/**
	 * Performs the sell event associated with LargeBolt on the owner.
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
	 * Getter for LargeBolt selling credits.
	 *
	 * @return String representing the sell event description.
	 */
	@Override
	public int getSellingCredits() {
		return sellingCredits;
	}
}
