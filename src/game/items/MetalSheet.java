package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Sellable;
import game.actions.SellAction;

import java.util.Random;

/**
 * A class that represents the metal sheets item.
 *
 * Created by:
 * @author Woo Jun Jian
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.1
 */
public class MetalSheet extends Item implements Sellable {

	/**
	 * Chance of alternative sold event occuring.
	 */
	private static final double SOLD_EVENT_CHANCE = 0.6;

	/**
	 * An integer representing number of credits the MetalSheet can be sold at.
	 */
	private int sellingCredits = 20;

	/***
	 * Constructor for a MetalSheet with the pre-defined name, display character, and portability.
	 */
	public MetalSheet() {
		super("Metal Sheet", '%', true);
	}

	/**
	 * Determines the allowable actions that can be performed on another actor
	 * when an actor has a MetalSheet in their inventory.
	 * @param otherActor the other actor
	 * @param location the location of the other actor
	 * @return an ActionList of possible actions for the owner of the MetalSheet
	 */
	@Override
	public ActionList allowableActions(Actor otherActor, Location location){
		ActionList actions = new ActionList();
		if (otherActor.hasCapability(Ability.BUY_SCRAPS)){
			actions.add(new SellAction(this));
			return actions;
		}
		return actions;
	}

	/**
	 * Performs the sell event associated with MetalSheet on the owner.
	 *
	 * @param actor the Actor that the sell event is performed on.
	 */
	@Override
	public void sellItem(Actor actor) {
		Random rand = new Random();
		double sellingChance = rand.nextDouble();

		// remove item from player's inventory
		actor.removeItemFromInventory(this);

		if (sellingChance < SOLD_EVENT_CHANCE){
			this.sellingCredits = 10;
			actor.addBalance(this.sellingCredits);
		}
		else{
			actor.addBalance(sellingCredits);
		}
	}

	/**
	 * Getter for selling credits of MetalSheet.
	 *
	 * @return String representing the sell event description.
	 */
	@Override
	public int getSellingCredits() {
		return this.sellingCredits;
	}

}
