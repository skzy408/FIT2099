package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Consumable;

/**
 * This class represents the action of consuming a consumable item by an actor.
 *
 * @author Woo Jun Jian
 * @version 1.0.1
 */
public class ConsumeAction extends Action {
	/**
	 * The Consumable to be consumed.
	 */
	private final Consumable consumable;

	/**
	 * Constructor of ConsumeAction with the specified consumable.
	 *
	 * @param consumable the Consumable to be consumed
	 */
	public ConsumeAction(Consumable consumable){
		this.consumable = consumable;
	}

	/**
	 * Executes the consume action.
	 *
	 * @param actor the Actor that will be consuming
	 * @param map the GameMap where the consumption is taking place
	 * @return a String describing the result of the consumption
	 */
	@Override
	public String execute(Actor actor, GameMap map) {
		return consumable.consume(actor);
	}

	/**
	 * A quick description of the consume action to be displayed in the menu.
	 *
	 * @param actor the Actor that will be consuming
	 * @return a String describing the ConsumeAction
	 */
	@Override
	public String menuDescription(Actor actor) {
		return actor + " consumes " + consumable;
	}
}
