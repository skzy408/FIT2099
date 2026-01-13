package game;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * A class representing the ability for an item to be sold.
 *
 * @author Jessica Taing
 * @version 1.0.0
 */

public interface Sellable {

    /**
     * Performs the event associated with an Item on the actor.
     *
     * @param actor the Actor that the sell event is performed on.
     */
    void sellItem(Actor actor);

    /**
     * Getter for credits that the Item is sold at.
     *
     * @return String representing the sell event description.
     */
    int getSellingCredits();

}
