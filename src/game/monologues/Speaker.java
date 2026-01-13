package game.monologues;

import edu.monash.fit2099.engine.actors.Actor;

import java.util.ArrayList;
import java.util.Random;

/**
 * An interface that represents all the entities that can perform monologue.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public interface Speaker {

    /**
     * Default method for all the speakers.
     * From the ArrayList of monologues passed in, based on the actor's condition, randomly return one monologue.
     *
     * @param monologues an arrayList of Monologues to be performed
     * @param actor the actor that is listening to the monologue
     * @return a randomly chosen content of the monologue.
     */
    default String  generateMonologue(ArrayList<Monologue> monologues, Actor actor) {
        ArrayList<String> availableMonologues = new ArrayList<>();
        for (Monologue monologue : monologues) {
            if (monologue.applyCondition(actor)) {
                availableMonologues.add(monologue.getMessage());
            }
        }
        Random rand = new Random();
        String chosenMonologue = availableMonologues.get(rand.nextInt(availableMonologues.size()));
        return String.format("%s: \"%s\"", this, chosenMonologue);
    };
}
