package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.Status;
import java.util.ArrayList;
import java.util.Random;

/**
 * A behaviour representing the decision-making of an actor to attack other actors.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class AttackBehaviour implements Behaviour {
	/**
	 * A random number generator.
	 */
	private final Random rand = new Random();

	/**
	 * Decides if an action is possible and returns it if possible but null otherwise.
	 *
	 * @param actor the Actor performing the Behaviour
	 * @param map the GameMap containing the Actor
	 * @return the Action to be performed, or null if no action is available
	 */
	@Override
	public Action getAction(Actor actor, GameMap map) {
		ArrayList<Action> actions = new ArrayList<>();

		for (Exit exit : map.locationOf(actor).getExits()) {
			Location destination = exit.getDestination();
			if (destination.containsAnActor()) {
				Actor target = destination.getActor();
				if (!target.hasCapability(Status.CANNOT_BE_ATTACKED)){
					if (!target.hasCapability(Status.HOSTILE_TO_INTERN)) {
						actions.add(new AttackAction(target, exit.getName()));
					}
				}
			}
		}

		if (!actions.isEmpty()) {
			return actions.get(rand.nextInt(actions.size()));
		} else {
			return null;
		}
	}
}
