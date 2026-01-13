package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.items.GenericItemFactory;
import java.util.List;
import java.util.Random;

/**
 * A class that represents a generic tree stage that can bear fruit
 */
public abstract class FruitBearingTreeStage implements TreeStage{
	/**
	 * A random number generator.
	 */
	private final Random rand = new Random();

	/**
	 * The integer upper bound for the drop chance of the fruit per tick.
	 */
	public static final int FRUIT_DROP_RATE_UPPER_BOUND = 100;

	/**
	 * The numerator used in determining the drop chance of a fruit.
	 */
	private int fruitDropRateNumerator;

	/**
	 * The item factory used to instantiate the item to be dropped.
	 */
	private GenericItemFactory<?> dropFactory;

	/**
	 * Constructor for FruitBearingTreeStage for use in children classes.
	 * @param fruitDropRateNumerator an integer representing the drop chance out of the upper bound for a fruit to drop
	 * @param dropFactory a GenericItemFactory for the item(fruit) to be dropped
	 */
	public FruitBearingTreeStage(int fruitDropRateNumerator, GenericItemFactory<?> dropFactory){
		this.fruitDropRateNumerator = fruitDropRateNumerator;
		this.dropFactory = dropFactory;
	}

	/**
	 * Represents the passing of a single unit of time. Rolls the chance to drop a fruit.
	 * @param isCurrentStage a boolean specifying whether the FruitBearingTreeStage is being ticked as an active stage or ticked in the background.
	 * @param location the location of the Tree that this FruitBearingTreeStage exists at
	 */
	public void tick(boolean isCurrentStage, Location location){
		if (isCurrentStage) {
			if (rand.nextInt(FRUIT_DROP_RATE_UPPER_BOUND) <= fruitDropRateNumerator) {
				List<Exit> exits = location.getExits();
				exits
						.get(rand.nextInt(exits.size()))
						.getDestination()
						.addItem(dropFactory.createInstance());
			}
		}
	}
}
