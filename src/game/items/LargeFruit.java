package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Consumable;
import game.Sellable;
import game.actions.ConsumeAction;
import game.actions.SellAction;

/**
 * A class that represents a large fruit item.
 * Created by:
 * @author Woo Jun Jian
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.1
 */
public class LargeFruit extends Item implements Consumable, Sellable {
	/**
	 * The amount of hit points the large fruit heals when consumed.
	 */
	private int hpHealAmount = 2;

	/**
	 * The GenericItemFactory for generating a simple LargeFruit
	 */
	public static final GenericItemFactory<LargeFruit> FACTORY = LargeFruit::new;

	/**
	 * An integer representing number of credits the LargeFruit can be sold at.
	 */
	private final int sellingCredits = 30;

	/**
	 * Constructor for LargeFruit class which uses pre-set literals for instance values.
	 */
	public LargeFruit() {
		super("Large Fruit", 'O', true);
	}

	/**
	 * Retrieves the amount of hit points the LargeFruit heals when consumed.
	 *
	 * @return the amount of hit points the LargeFruit heals
	 */
	public int getHpHealAmount() {
		return hpHealAmount;
	}

	/**
	 * Performs the action of consuming the LargeFruit, healing the Actor and removing the fruit from the Actor's inventory.
	 *
	 * @param actor the Actor consuming the fruit
	 * @return a String describing the result of the consumption
	 */
	@Override
	public String consume(Actor actor) {
		actor.heal(getHpHealAmount());
		actor.removeItemFromInventory(this);
		return String.format("%s is healed by %d hp", actor, getHpHealAmount());
	}

	/**
	 * Determines the allowable actions when the actor has a LargeFruit in their inventory.
	 *
	 * @param owner the Actor owning the large fruit
	 * @return an ActionList of possible actions for the owner of the large fruit
	 */
	@Override
	public ActionList allowableActions(Actor owner) {
		ActionList actions = new ActionList();
		actions.add(new ConsumeAction(this));
		return actions;
	}

	/**
	 * Determines the allowable actions that can be performed on another actor
	 * when an actor has a LargeFruit in their inventory.
	 *
	 * @param otherActor the other actor
	 * @param location the location of the other actor
	 * @return an ActionList of possible actions for the owner of the LargeFruit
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
	 * Performs the sell event associated with LargeFruit on the owner.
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
	 * Getter for selling credits of LargeFruit.
	 *
	 * @return String representing the sell event description.
	 */
	@Override
	public int getSellingCredits() {
		return sellingCredits;
	}
}
