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

import java.util.Random;

/**
 * A class that represents a Pot of Gold.
 *
 * Created by:
 * @author Samantha Khoo
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.0
 */
public class PotOfGold extends Item implements Consumable, Sellable {
    /**
     * Default name of Pot of Gold.
     */
    private static final String DEFAULT_NAME = "Pot of Gold";
    /**
     * Default display character of Pot of Gold.
     */
    private static final char DEFAULT_DISPLAY_CHAR = '$';
    /**
     * Number of credits the pot of gold is worth.
     */
    private final int credits = 10;

    /**
     * Chance of alternative sold event occuring.
     */
    private static final double SOLD_EVENT_CHANCE = 0.25;

    /**
     * An integer representing number of credits the PotOfGold can be sold at.
     */
    private int sellingCredits = 500;

    /**
     * A random number generator.
     */
    private final Random rand = new Random();


    /**
     * Constructor for Pot of Gold class.
     */
    public PotOfGold() {
        super(DEFAULT_NAME, DEFAULT_DISPLAY_CHAR, true);
    }

    /**
     * Gets the number of credits of a Pot of Gold.
     *
     * @return an integer representing the number of credits
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Performs the action of consuming a Puddle, then increases the actor's maximum hit points.
     *
     * @param actor the actor consuming the item
     * @return a string describing the consumption
     */
    @Override
    public String consume(Actor actor) {
        actor.addBalance(getCredits());
        actor.removeItemFromInventory(this);
        return String.format("%s empties a %s and gains %d credits. The rest are withheld as tax by factory.", actor, this, getCredits());
    }

    /**
     * Determines the allowable actions when the actor has a Pot of Gold in their inventory.
     * @param owner the actor that owns the item
     * @return an ActionList of possible actions for the owner of the Pot of Gold
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Determines the allowable actions that can be performed on another actor
     * when an actor has a PotOfGold in their inventory.
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return an ActionList of possible actions for the owner of the PotOfGold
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
     * Performs the sell event associated with PotOfGold on the owner.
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
        } else{
            this.sellingCredits = 0;
        }
    }

    /**
     * Getter for selling credits of PotOfGold.
     *
     * @return String representing the sell event description.
     */
    @Override
    public int getSellingCredits() {
        return this.sellingCredits;
    }
}
