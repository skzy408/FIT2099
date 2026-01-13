package game.printers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.items.ToiletPaperRoll;

/**
 * Class that handles the printing of the ToiletPaperRoll item in computer terminal.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class ToiletRollPrinter extends Printer {

    /**
     * The Upper Bound of chance (acts as the denominator to the chance instance variable).
     */
    private static final int CHANCE_UPPER_BOUND = 100;

    /**
     * Constructor for a ToiletRollPrinter.
     *
     * @param initialPrice The initial price of the toilet paper roll.
     * @param chance The chance that the computer terminal will reduce the initial price of the toilet paper roll from 5 to 1.
     */
    public ToiletRollPrinter(int initialPrice, int chance) {
        this.printInstance = this.createPrintInstance();
        this.initialPrice = initialPrice;
        this.chance = chance;
    }

    /**
     * The method that contains the main logic when purchasing the item through computer terminal.
     * By default, there is a 75% chance the terminal charge the actor 1 credit instead of 5 credit.
     *
     * @param actor The actor who is currently purchasing the item
     * @return A string that describes how the printing action goes
     */
    @Override
    public String print(Actor actor) {
        int price = this.initialPrice;
        if (rand.nextInt(CHANCE_UPPER_BOUND) + 1 <= this.chance) {
            price = 1;
        }
        return this.defaultPurchaseTransaction(actor, price);
    }

    /**
     * The method simply returns the item the printer was supposed to print.
     *
     * @return an Item which the printer will print.
     */
    public Item createPrintInstance() {
        return new ToiletPaperRoll();
    }

}
