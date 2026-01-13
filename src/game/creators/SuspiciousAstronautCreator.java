package game.creators;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.SuspiciousAstronaut;

/**
 * A creator that creates instances of HuntsmanSpider actors.
 *
 * @author Woo Jun Jian
 * @version 1.0.1
 */
public class SuspiciousAstronautCreator implements ActorCreator{
	/**
	 * Creates a new SuspiciousAstronaut instance.
	 * @return a new SuspiciousAstronaut instance
	 */
	@Override
	public Actor spawnNew() {
		return new SuspiciousAstronaut();
	}
}
