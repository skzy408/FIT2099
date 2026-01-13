package game.printers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.items.Theseus;

/**
 * TheseusPrinter class is responsible for creating and managing a print instance of the Theseus item.
 * It handles the pricing and purchase transaction of the item in the Computer Terminal.
 *
 * @author Samantha Khoo
 * @version 1.0.0
 */
public class TheseusPrinter extends Printer {

    /**
     * Constructor for the TheseusPrinter.
     * Initializes the print instance, initial price, and chance.
     *
     * @param initialPrice The initial price of the Theseus item
     * @param chance The chance associated with the printer
     */
    public TheseusPrinter(int initialPrice, int chance) {
        this.printInstance = this.createPrintInstance();
        this.initialPrice = initialPrice;
        this.chance = chance;
    }

    /**
     * Processes the printing (purchase transaction) of the Theseus item for the given actor.
     *
     * @param actor The actor attempting to print (purchase) the item
     * @return A string representing the result of the purchase transaction
     */
    @Override
    public String print(Actor actor) {
        int price = this.initialPrice;
        return this.defaultPurchaseTransaction(actor, price);
    }

    /**
     * Creates an instance of the Theseus item.
     *
     * @return A new Theseus item
     */
    @Override
    public Item createPrintInstance() {
        return new Theseus();
    }
}
