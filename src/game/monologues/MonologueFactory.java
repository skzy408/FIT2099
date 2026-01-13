package game.monologues;

import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

import java.util.ArrayList;

/**
 * A factory class that instantiate all the required Monologue class.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class MonologueFactory {

    /**
     * The upper bound for inventory size for the condition to be true.
     */
    private static final int INVENTORY_SIZE_UPPER_BOUND = 10;
    /**
     * The upper bound for actor's credit for the condition to be true.
     */
    private static final int CREDIT_UPPER_BOUND = 50;
    /**
     * The lower bound for actor's health for the condition to be true.
     */
    private static final int HEALTH_LOWER_BOUND = 2;

    /**
     * A static method that instantiate all the required Monologue class for the Astley AI device.
     *
     * @return an ArrayList of monologues that will be passed to the MonologueAction.
     */
    public static ArrayList<Monologue> getAstleyAIMonologues() {
        ArrayList<Monologue> monologues = new ArrayList<>();
        Monologue valuableIntern = new Monologue(actor -> true, "The factory will never gonna give you up, valuable intern!");
        monologues.add(valuableIntern);
        Monologue staffBenefits = new Monologue(actor -> true, "We promise we never gonna let you down with a range of staff benefits.");
        monologues.add(staffBenefits);
        Monologue desertIntern = new Monologue(actor -> true, "We never gonna run around and desert you, dear intern!");
        monologues.add(desertIntern);
        Monologue itemMonologue = new Monologue(actor -> actor.getItemInventory().size() > INVENTORY_SIZE_UPPER_BOUND, "We never gonna make you cry with unfair compensation.");
        monologues.add(itemMonologue);
        Monologue creditMonologue = new Monologue(actor -> actor.getBalance() > CREDIT_UPPER_BOUND, "Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.");
        monologues.add(creditMonologue);
        Monologue healthMonologue = new Monologue(actor -> actor.getAttribute(BaseActorAttributes.HEALTH) < HEALTH_LOWER_BOUND, "Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        monologues.add(healthMonologue);
        return monologues;
    }

}
