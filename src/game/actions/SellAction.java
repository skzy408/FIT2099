package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Sellable;

/**
 * A class representing an action to sell an Item.
 *
 * @author Jessica Taing
 * @version 1.0.0
 */

public class SellAction extends Action {

    private final Sellable sellable;

    /**
     * A constructor.
     * @param sellable the Item to be sold
     */
    public SellAction(Sellable sellable){
        this.sellable = sellable;
    }

    /**
     * Executes the sell action event associated with the Item.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return String representing the description of the sell event.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        this.sellable.sellItem(actor);

        if (!actor.isConscious()){
            return actor + " tried to sell " + this.sellable + " for " + this.sellable.getSellingCredits() + " credits but met their demise at the hands of Humanoid\n" + actor.unconscious(map);
        }
        else{

            return actor + " sells " + this.sellable + " for " + this.sellable.getSellingCredits() + " credits ";
        }
    }

    /**
     * Displays the menu description of the sell action.
     *
     * @param actor The actor performing the action.
     * @return String representing the menu description of the sell action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + this.sellable;
    }
}
