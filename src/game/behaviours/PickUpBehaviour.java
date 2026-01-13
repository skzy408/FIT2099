package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * A behaviour representing the decision-making of an actor to pick up items on the ground.
 *
 * @author Jessica Taing
 * @version 1.0.0
 */

public class PickUpBehaviour implements Behaviour {

    /**
     * A random number generator.
     */
    private final Random rand = new Random();

    /**
     * Returns a PickUpAction if there is a portable item that can be picked up. Returns null otherwise.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return the PickUpAction on the item, null if no items can be picked up
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        Location here = map.locationOf(actor);
        if (!here.getItems().isEmpty()){
            for (Item item : here.getItems()) {
                actions.add(item.getPickUpAction(actor));
            }
        }

        if (!actions.isEmpty()) {
            return actions.get(rand.nextInt(actions.size()));
        } else {
            return null;
        }
    }
}
