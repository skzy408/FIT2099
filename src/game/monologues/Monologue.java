package game.monologues;

import edu.monash.fit2099.engine.actors.Actor;

import java.util.function.Predicate;

/**
 * The class that represent types of monologue.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class Monologue {

    /**
     * The condition that it needs to meet so that the monologue can be performed.
     */
    private Predicate<Actor> condition;
    /**
     * The content of the monologue.
     */
    private String message;

    /**
     * Constructor for the monologue class.
     *
     * @param condition the condition that it needs to meet so that the monologue can be performed.
     * @param message the content of the monologue.
     */
    public Monologue(Predicate<Actor> condition, String message) {
        this.condition = condition;
        this.message = message;
    }

    /**
     * Evaluates the condition and return a boolean value
     * @param actor the actor that is listening to the monologue
     * @return a boolean value
     */
    public boolean applyCondition(Actor actor) {
        return condition.test(actor);
    }

    /**
     * Getter method for the content of the monologue
     * @return a string which is the content of the monologue
     */
    public String getMessage() {
        return message;
    }

}
