package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Sellable;
import game.actions.SellAction;

import java.util.Random;

/**
 * Class that represents toilet paper roll item in the game.
 *
 * Created by:
 * @author Yee Zi Le
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.1
 */
public class ToiletPaperRoll extends Item implements Sellable {

    /**
     * An integer representing number of credits the ToiletPaperRoll can be sold at.
     */
    private final int sellingCredits = 1;

    /**
     * Chance of alternative sold event occuring.
     */
    private static final double SOLD_EVENT_CHANCE = 0.5;

    /**
     * A random number generator.
     */
    private final Random rand = new Random();


    /***
     * Constructor.
     */
    public ToiletPaperRoll() {
        super("Toilet Paper Roll", 's', true);
    }

    /**
     * Determines the allowable actions that can be performed on another actor
     * when an actor has a ToiletPaperRoll in their inventory.
     *
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return an ActionList of possible actions for the owner of the ToiletPaperRoll
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Ability.BUY_SCRAPS)){
            actions.add(new SellAction(this));
            return actions;
        }
        return actions;
    }

    /**
     * Performs the sell event associated with ToiletPaperRoll on the owner.
     *
     * @param actor the Actor that the sell event is performed on.
     */
    @Override
    public void sellItem(Actor actor) {
        double sellingChance = rand.nextDouble();

        // remove item from player's inventory
        actor.removeItemFromInventory(this);

        if (sellingChance >= SOLD_EVENT_CHANCE){
            actor.addBalance(sellingCredits);
        }
        else{
            int health = actor.getAttribute(BaseActorAttributes.HEALTH);
            actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, health);
        }
    }

    /**
     * Getter for selling credits of Toilet Paper Roll.
     *
     * @return String representing the sell event description.
     */
    @Override
    public int getSellingCredits() {
        return this.sellingCredits;
    }
}
