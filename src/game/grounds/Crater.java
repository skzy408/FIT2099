package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.creators.ActorCreator;

/**
 * A class representing a crater ground that can spawn Actors on it.
 *
 * @author Woo Jun Jian
 * @version 1.0.1
 */
public class Crater extends Ground {
	/**
	 * The actor creator responsible for spawning actors in the crater.
	 */
	private final ActorCreator actorCreator;

	/**
	 * Constructor for Crater with a specified ActorCreator with default value for spawn rate.
	 *
	 * @param actorCreator the ActorCreator to be used to spawn new actors
	 */
	public Crater(ActorCreator actorCreator) {
		super('u');
		this.actorCreator = actorCreator;
	}

	/**
	 * Method that runs when time has advanced. Places a new actor onto map if creator spawns an actor.
	 *
	 * @param location the location at which the Crater is on
	 */
	@Override
	public void tick(Location location) {
		Actor newActor = null;
		super.tick(location);
		if (!location.containsAnActor())
 			newActor = actorCreator.spawnNew();
			if (newActor != null){
				location.addActor(newActor);
			}
	}
}
