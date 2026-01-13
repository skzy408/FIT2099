package game.creators;

import edu.monash.fit2099.engine.actors.Actor;
import java.util.Random;

/**
 * A Wrapper class that wraps an ActorCreator instance to apply probability spawning logic.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class ProbabilityCreator implements ActorCreator {

	/**
	 * A random number generator.
	 */
	private final Random rand = new Random();

	/**
	 * The actorCreator that will be used to spawn new instances.
	 */
	private ActorCreator actorCreator;

	/**
	 * The default most commonly-used spawn rate numerator out of 100 (the spawn_rate_upper_bound constant).
	 */
	private static final int DEFAULT_SPAWN_RATE_NUMERATOR = 5;

	/**
	 * The Upper Bound of spawn rate that acts as the denominator of the spawn rate.
	 */
	private static final int SPAWN_RATE_UPPER_BOUND = 100;

	/**
	 * The spawn rate numerator that will be used in the probability logic.
	 */
	private int spawnRateNumerator;

	/**
	 * Constructor of ProbabilityCreator that utilizes the default spawn rate numerator.
	 * @param actorCreator the ActorCreator instance to be wrapped.
	 */
	public ProbabilityCreator(ActorCreator actorCreator){
		this.actorCreator = actorCreator;
		this.spawnRateNumerator = DEFAULT_SPAWN_RATE_NUMERATOR;
	}

	/**
	 * Constructor of ProbabilityCreator that utilizes a customized spawn rate numerator.
	 * @param actorCreator the ActorCreator instance to be wrapped.
	 * @param spawnRateNumerator the customized spawn rate to be used.
	 */
	public ProbabilityCreator(ActorCreator actorCreator,int spawnRateNumerator){
		this.actorCreator = actorCreator;
		this.spawnRateNumerator = spawnRateNumerator;
	}

	/**
	 * Returns the result of the actorCreator's spawnNew method if random number generated is within accepted range,
	 * otherwise no instances will be spawned.
	 * @return the Actor spawned by the actorCreator's spawnNew() method if satisfies spawn Probability, otherwise null
	 */
	@Override
	public Actor spawnNew() {
		if (rand.nextInt(SPAWN_RATE_UPPER_BOUND) < spawnRateNumerator){
			return actorCreator.spawnNew();
		}
		return null;
	}


}
