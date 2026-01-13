package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Consumable;
import game.actions.ConsumeAction;

/**
 * A class that represents a puddle in the map.
 *
 * @author Samantha Khoo
 * @version 1.0.1
 */
public class Puddle extends Ground implements Consumable {
    /**
     * Default name of Puddle.
     */
    private static final String DEFAULT_NAME = "a random puddle of water";
    /**
     * Default display character of Puddle.
     */
    private static final char DEFAULT_DISPLAY_CHAR = '~';
    /**
     * Number of points that a puddle increases an actor's maximum hit points.
     */
    private final int points = 1;

    /**
     * Constructor for a puddle with the default display character.
     */
    public Puddle() {
        super(DEFAULT_DISPLAY_CHAR);
    }

    /**
     * Gets the number of points of a puddle.
     * @return The number of points.
     */
    public int getPoints() {
        return points;
    }

    /**
     * Performs the action of consuming the Puddle, increasing the Actor's maximum hitpoints
     *
     * @param actor the actor consuming the item
     * @return a String describing the result of the consumption
     */
    @Override
    public String consume(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, getPoints());
        return String.format("%s drinks %s. %s feels invigorated.", actor, this, actor);
    }

    /**
     * Determines the allowable actions when the actor is standing directly on top of a Puddle
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return an ActionList of possible actions for the actor on the Puddle
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor()) {
            actions.add(new ConsumeAction(this));
        }
        return actions;
    }

    /**
     * toString method for Puddle
     *
     * @return the name of the item to be displayed
     */
    @Override
    public String toString() {
        return DEFAULT_NAME;
    }
}
