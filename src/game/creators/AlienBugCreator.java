package game.creators;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.AlienBug;

/**
 * A creator that creates instances of AlienBug actors.
 *
 * @author Woo Jun Jian
 * @version 1.0.1
 */
public class AlienBugCreator implements ActorCreator {
	/**
	 * Creates a new AlienBug instance.
	 * @return a new AlienBug instance
	 */
	@Override
	public Actor spawnNew() {
		return new AlienBug();
	}
}
