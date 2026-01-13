package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.monologues.Monologue;
import game.monologues.Speaker;

import java.util.ArrayList;

/**
 * This class represents the Action that an actor listens to a monologue.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class MonologueAction extends Action {

    /**
     * The array of monologue to choose from.
     */
    private ArrayList<Monologue> monologues;

    /**
     * The entity that is performing the monologue.
     */
    private Speaker speaker;

    /**
     * Constructor of this class
     * @param monologues the array of monologue to choose from
     * @param speaker the entity that is performing the monologue
     */
    public MonologueAction(ArrayList<Monologue> monologues, Speaker speaker) {
        this.monologues = monologues;
        this.speaker = speaker;
    }

    /**
     * Executes the monologue action
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a String describing the result of the monologue
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return this.speaker.generateMonologue(monologues, actor);
    }

    /**
     * A quick description of the monologue action to be displayed in the menu.
     *
     * @param actor the Actor that will be listening to the monologue
     * @return a String describing the MonologueAction
     */
    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s listens to %s", actor, this.speaker);
    }
}
