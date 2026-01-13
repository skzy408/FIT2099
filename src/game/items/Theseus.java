package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;

/**
 * Theseus class represents a special item in the game that allows a player to teleport
 * anywhere in the current game map.

 *
 * @author Samantha Khoo
 * @version 1.0.0
 */
public class Theseus extends Item {
    /**
     * Constructor for the Theseus item.
     * Initializes the item with its name, display character, and portability.
     */
    public Theseus() {
        super("THESEUS", '^', true);
    }

    /**
     * Returns the actions that can be performed with this item.
     * In this case, it allows the teleport action.
     *
     * @param location The location of the item
     * @return An ActionList containing the allowable actions
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();
        actions.add(new TeleportAction(this));
        return actions;
    }
}
