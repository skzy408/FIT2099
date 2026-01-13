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
 * A class that represents a jar of pickles item.
 *
 * Created by:
 * @author Samantha Khoo
 * Modified by:
 * @author Jessica Taing
 * @version 1.0.1
 */
public class JarOfPickles extends Item implements Consumable, Sellable {
    /**
     * Default name of Jar of Pickles.
     */
    private static final String DEFAULT_NAME = "Jar of Pickles";
    /**
     * Default display character of Jar of Pickles.
     */
    private static final char DEFAULT_DISPLAY_CHAR = 'n';
    /**
     * The number of hit points the Jar of Pickles heals or hurts when consumed.
     */
    private final int points = 1;
    /**
     * True if Jar of Pickles is expired, false if not.
     */
    private boolean expired;
    /**
     * Chance of Jar of Pickles being expired upon initialization
     */
    private final double expiredChance = 0.5;

    /**
     * Chance of alternative sold event occuring.
     */
    private static final double SOLD_EVENT_CHANCE = 0.5;

    /**
     * An integer representing number of credits the JarOfPickles can be sold at.
     */
    private int sellingCredits = 25;


    /**
     * Constructor for Jar of Pickles class.
     * Randomly sets the expired state when initialized.
     */
    public JarOfPickles() {
        super(DEFAULT_NAME, DEFAULT_DISPLAY_CHAR, true);
        this.expired = Math.random() < expiredChance;
    }

    /**
     * Gets the number of hit points a Jar of Pickles heals/hurts.
     *
     * @return an integer representing hit points
     */
    public int getPoints() {
        return points;
    }

    /**
     * Performs the action of consuming the Jar of Pickles,
     * healing/hurting the Actor and removing the jar from the Actor's inventory.
     *
     * @param actor the actor consuming the item
     * @return a string describing the consumption
     */
    @Override
    public String consume(Actor actor) {
        String res;
        int affectPoints = getPoints();
        if (expired) {
            actor.hurt(affectPoints);
            res = String.format("%s consumed an expired %s. %s feels sick.", actor, this, actor);
        } else {
            actor.heal(affectPoints);
            res = String.format("%s consumed a fresh %s. %s feels invigorated.", actor, this, actor);
        }
        actor.removeItemFromInventory(this);
        return res;
    }

    /**
     * Determines the allowable actions when the actor has a Jar of Pickles in their inventory.
     *
     * @param owner the actor that owns the item
     * @return an ActionList of possible actions for the owner of the jar of pickles
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Determines the allowable actions that can be performed on another actor
     * when an actor has a Jar of Pickles in their inventory.
     *
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return an ActionList of possible actions for the owner of the jar of pickles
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
     * Performs the sell event associated with JarOfPickles on the owner.
     *
     * @param actor the Actor that the sell event is performed on.
     */
    @Override
    public void sellItem(Actor actor) {
        Random rand = new Random();
        double sellingChance = rand.nextDouble();

        // remove item from player's inventory
        actor.removeItemFromInventory(this);

        if (sellingChance >= SOLD_EVENT_CHANCE){
            this.sellingCredits = sellingCredits * 2;
            actor.addBalance(sellingCredits);
        }
        else{
            actor.addBalance(sellingCredits);
        }
    }

    /**
     * Getter for selling credits of JarOfPickles.
     *
     * @return String representing the sell event description.
     */
    @Override
    public int getSellingCredits() {
        return sellingCredits;
    }

}
