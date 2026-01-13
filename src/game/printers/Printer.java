package game.printers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

import java.util.Random;

/**
 * Class that handles the printing an item in computer terminal
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public abstract class Printer {

    /**
     * The initial price of item to be printed.
     */
    protected int initialPrice;

    /**
     * The chance that the computer terminal increase or decrease the price.
     */
    protected int chance;

    /**
     * The item that the specific printer class will print.
     */
    protected Item printInstance;

    /**
     * Random number generator.
     */
    protected Random rand = new Random();

    /**
     * The method that contains the main logic when purchasing the item through computer terminal.
     *
     * @param actor The actor who is currently purchasing the item
     * @return A string that describes how the printing action goes
     */
    public abstract String print(Actor actor);

    /**
     * The method simply returns the item the printer was supposed to print.
     *
     * @return an Item which the printer will print.
     */
    public abstract Item createPrintInstance();

    /**
     * Getter for the printInstance.
     * @return the printInstance attribute
     */
    public Item getPrintInstance() {
        return this.printInstance;
    };

    /**
     * The default behaviour of the purchase transaction through the computer terminal.
     * Checks if the actor has sufficient balance, if so, it will deduct the price from the balance and add that item to the actor's inventory.
     * @param actor The actor that is purchasing the item
     * @param price The final price of the item
     * @return A string describing how the purchase action goes.
     */
    public String defaultPurchaseTransaction(Actor actor, int price) {
        String ret;
        if (actor.getBalance() >= price) {
            actor.deductBalance(price);
            actor.addItemToInventory(this.createPrintInstance());
            ret = String.format("%s successfully purchased %s for %d credits.", actor, this.printInstance, price);
        } else {
            ret = String.format("Insufficient fund! %s failed to purchase %s for %d credits.", actor, this.printInstance, price);
        }
        return ret;
    }
}
