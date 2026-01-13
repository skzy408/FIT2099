package game.creators;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface representing a creator/factory for actors in the game.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public interface ActorCreator {
    /**
     *  Spawns a new instance of an Actor. Can return null if an Actor should not be spawned.
     *
     * @return a new instance of the Actor
     */
    public Actor spawnNew();
}
