package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.Consumable;
import game.actions.ConsumeAction;

import java.util.Random;

/**
 * Class that represents the energy drink item.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class EnergyDrink extends Item implements Consumable {

    /**
     * The amount of hit points the actor will get when consumed energy drink.
     */
    private int hpHealAmount = 1;

    /***
     * Constructor.
     */
    public EnergyDrink() {
        super("Energy Drink", '*', true);
    }

    /**
     * Retrieves the amount of hit points the EnergyDrink heals when consumed.
     *
     * @return the amount of hit points the energy drink heals
     */
    public int getHpHealAmount() {
        return this.hpHealAmount;
    }

    /**
     * Performs the action of consuming the EnergyDrink, healing the Actor and removing the drink from the Actor's inventory.
     *
     * @param actor the Actor consuming the energy drink
     * @return a String describing the result of the consumption
     */
    @Override
    public String consume(Actor actor) {
        actor.heal(getHpHealAmount());
        actor.removeItemFromInventory(this);
        return String.format("%s drinks %s. %s feels energised.", actor, this, actor);
    }

    /**
     * Determines the allowable actions when the actor has a EnergyDrink in their inventory.
     *
     * @param owner the Actor owning the energy drink
     * @return an ActionList of possible actions for the owner of the energy drink
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }
}
