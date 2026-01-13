package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;

/**
 * TeleportAction class allows an actor to teleport to a random location on a given map.
 *
 * @author Samantha Khoo
 * @version 1.0.0
 */
public class TeleportAction extends Action {
    private final Random rand = new Random();
    /**
     * Item that allows player to teleport
     */
    private Item teleportableItem;

    /**
     * Constructor for the TeleportAction.
     *
     * @param teleportableItem The item that enables the teleportation
     */
    public TeleportAction(Item teleportableItem) {
        this.teleportableItem = teleportableItem;
    }

    /**
     * Executes the teleportation action.
     * The actor is moved to a random location on the map if the location is accessible.
     *
     * @param actor The actor performing the action
     * @param map The game map
     * @return A string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // get max width and height of map
        int width = map.getXRange().max();
        int height = map.getYRange().max();

        // generate random location on map
        int x = rand.nextInt(width);
        int y = rand.nextInt(height);
        Location newLocation = map.at(x, y);

        String result;
        if (newLocation.canActorEnter(actor)) {
            map.moveActor(actor, newLocation);
            result = actor + " has teleported to (" + newLocation.x() + ", " + newLocation.y() + ")";
        } else {
            result = "Teleportation has failed. Something is in the way.";
        }
        return result;
    }

    /**
     * Returns a description of the teleportation action for display in the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action in the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports with " + teleportableItem;
    }
}
