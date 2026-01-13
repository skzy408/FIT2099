package game.printers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.items.AstleyAI;

/**
 * Class that handles the printing of the AI device Astley in computer terminal.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class AstleyAIPrinter extends Printer{

    /**
     * Constructor for a AstleyAIPrinter.
     *
     * @param initialPrice The price of the Astley AI device.
     */
    public AstleyAIPrinter(int initialPrice) {
        this.printInstance = this.createPrintInstance();
        this.initialPrice = initialPrice;
    }

    /**
     * The method that handles the logic of printing the item and saving it to the actor's inventory.
     * Here, we simply use the default transaction.
     *
     * @param actor The actor who is currently purchasing the item
     * @return A string that describes how the printing action goes
     */
    @Override
    public String print(Actor actor) {
        return this.defaultPurchaseTransaction(actor, this.initialPrice);
    }

    /**
     * The method simply returns the item the printer was supposed to print.
     *
     * @return an Item which the printer will print.
     */
    @Override
    public Item createPrintInstance() {
        return new AstleyAI(1, 5);
    }
}
