package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.Consumable;
import game.actions.ConsumeAction;

/**
 * A class that represents a small fruit item.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class SmallFruit extends Item implements Consumable {
	/**
	 * The amount of hit points the small fruit heals when consumed.
	 */
	private int hpHealAmount = 1;

	/**
	 * The GenericItemFactory for generating a simple SmallFruit
	 */
	public static final GenericItemFactory<SmallFruit> FACTORY = SmallFruit::new;

	/**
	 * Constructor for SmallFruit class that uses pre-set literals for instance values.
	 */
	public SmallFruit() {
		super("Small Fruit", 'o', true);
	}

	/**
	 * Retrieves the amount of hit points the small fruit heals when consumed.
	 *
	 * @return the amount of hit points the small fruit heals
	 */
	public int getHpHealAmount() {
		return hpHealAmount;
	}

	/**
	 * Performs the action of consuming the SmallFruit, healing the Actor and removing the fruit from the Actor's inventory.
	 *
	 * @param actor the Actor consuming the fruit
	 * @return a String describing the result of the consumption
	 */
	public String consume(Actor actor) {
		actor.heal(getHpHealAmount());
		actor.removeItemFromInventory(this);
		return String.format("%s is healed by %d hp", actor, getHpHealAmount());
	}

	/**
	 * Determines the allowable actions when the actor has a SmallFruit in their inventory.
	 *
	 * @param owner the Actor owning the small fruit
	 * @return an ActionList of possible actions for the owner of the small fruit
	 */
	@Override
	public ActionList allowableActions(Actor owner) {
		ActionList actions = new ActionList();
		actions.add(new ConsumeAction(this));
		return actions;
	}
}
