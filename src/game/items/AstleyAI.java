package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.MonologueAction;
import game.monologues.MonologueFactory;
import game.monologues.Speaker;

/**
 * This class represents the AI device call Astley.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class AstleyAI extends Item implements Speaker {

    /**
     * The subscription fee of the AI device.
     */
    private int subscriptionFee;
    /**
     * The billing cycle of the AI device.
     */
    private int billingCycle;
    /**
     * A counter to count the current state in the billing cycle.
     */
    private int counter;
    /**
     * A boolean that represents is the subscription active at the moment.
     */
    private boolean subscriptionActive;

    /**
     * Constructor for this class.
     *
     * @param subscriptionFee the subscription fee of the monologue service.
     * @param billingCycle the billing cycle of the AI device in ticks.
     */
    public AstleyAI(int subscriptionFee, int billingCycle) {
        super("Astley, an AI device", 'z', true);
        this.subscriptionFee = subscriptionFee;
        this.counter = 0;
        this.billingCycle = billingCycle;
        this.subscriptionActive = true;
    }

    /**
     * Method that runs when time has advanced.
     * Every five ticks, the AI device will charge the subscription fee once from the actor.
     *
     * @param currentLocation The location of the actor carrying this Item.
     * @param actor The actor carrying this Item.
     */
    @Override
    public void tick(Location currentLocation, Actor actor) {
        Display display = new Display();
        counter += 1;
        if (counter % billingCycle == 0 && actor.hasCapability(Ability.HAS_CREDIT)) {
            if (actor.getBalance() >= subscriptionFee) {
                subscriptionActive = true;
                actor.deductBalance(subscriptionFee);
                display.println("Subscription payment received!");
            } else {
                subscriptionActive = false;
                display.println("Subscription paused due to insufficient balance!");
            }
        }
    }

    /**
     * Determines the allowable actions when the actor has an Astley AI device in their inventory.
     * If the subscription is active, returns an ActionList that contains a MonologueAction.
     *
     * @param owner the actor that owns the item
     * @return an ActionList of possible actions when the actor has the device in their inventory.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        if (subscriptionActive && owner.hasCapability(Ability.HAS_CREDIT)) {
            actions.add(new MonologueAction(MonologueFactory.getAstleyAIMonologues(), this));
        }
        return actions;
    }
}
