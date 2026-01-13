package game.printers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.items.DragonSlayerSword;

/**
 * Class that handles the printing of the DragonSlayerSword item in computer terminal.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class DragonSlayerSwordPrinter extends Printer {

    /**
     * The Upper Bound of chance (acts as the denominator to the chance instance variable).
     */
    private static final int CHANCE_UPPER_BOUND = 100;

    /**
     * Constructor for a DragonSlayerSwordPrinter.
     *
     * @param initialPrice The initial price of the dragon slayer sword.
     * @param chance The chance that the computer terminal throws error and taking the credit without printing out the weapon.
     */
    public DragonSlayerSwordPrinter(int initialPrice, int chance) {
        this.printInstance = this.createPrintInstance();
        this.initialPrice = initialPrice;
        this.chance = chance;
    }

    /**
     * The method that contains the main logic when purchasing the item through computer terminal.
     * By default, there is a 50% chance that the terminal charge the player 100 credits, but does not print out the sword.
     *
     * @param actor The actor who is currently purchasing the item
     * @return A string that describes how the printing action goes
     */
    @Override
    public String print(Actor actor) {
        String ret;
        int price = this.initialPrice;
        if (actor.getBalance() >= price) {
            actor.deductBalance(price);
            if (rand.nextInt(CHANCE_UPPER_BOUND) + 1 <= this.chance) {
                actor.addItemToInventory(this.createPrintInstance());
                ret = String.format("%s successfully purchased %s for %d credits.", actor, this.printInstance, price);
            } else {
                ret = String.format("%d credits are taken from %s, but %s doesn't receive anything in return!", price, actor, actor);
            }
        } else {
            ret = String.format("Insufficient fund! %s failed to purchase %s for %d credits.", actor, this.printInstance, price);
        }
        return ret;
    }

    /**
     * The method simply returns the item the printer was supposed to print.
     *
     * @return an Item which the printer will print.
     */
    @Override
    public Item createPrintInstance() {
        return new DragonSlayerSword();
    }
}
