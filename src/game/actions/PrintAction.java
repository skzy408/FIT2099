package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printers.Printer;

/**
 * This class represents the action of printing an item from a computer terminal by an actor.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class PrintAction extends Action {

    /**
     * The printer that is printing the item.
     */
    private final Printer printer;

    /**
     * Constructor of PrintableAction with the specified Printer.
     *
     * @param printer the Printer to print the item
     */
    public PrintAction(Printer printer){
        this.printer = printer;
    }


    /**
     * Executes the printing action.
     *
     * @param actor The actor performing the printing action
     * @param map The map the actor is on
     * @return a String describing the result of the printing action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return this.printer.print(actor);
    }

    /**
     * A quick description of the printing action to be displayed in the menu.
     *
     * @param actor The actor that will be performing the printing action
     * @return A short string describing the PrintAction
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + this.printer.getPrintInstance();
    }
}
