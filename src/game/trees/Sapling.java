package game.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.items.SmallFruit;

/**
 * A class that represents the sapling stage of a Tree.
 *
 * @author Woo Jun Jian
 * @version 1.1.0
 */
public class Sapling extends FruitBearingTreeStage {

	/**
	 * The anonymous factory instance of TreeStageFactory functional interface that instantiates a new Sapling.
	 */
	public static final TreeStageFactory<Sapling> FACTORY = Sapling::new;

	/**
	 * An integer used to keep track of ticks remaining until its turn condition is satisfied.
	 */
	private int timeUntilTurn = 3;

	/**
	 * The default integer drop rate of SmallFruit from a Sapling stage out of 100
	 */
	private static final int FRUIT_DROP_RATE = 30;

	/**
	 * The pre-set display character of a Sapling
	 */
	private static final char DEFAULT_DISPLAY_CHAR = 't';

	/**
	 * Constructor for a Sapling TreeStage.
	 */
	public Sapling(){
		super(FRUIT_DROP_RATE, SmallFruit.FACTORY);
	}

	/**
	 * Retrieves the pre-defined display character that represents the sapling stage.
	 * @return the char that represents the sapling stage
	 */
	@Override
	public char getDisplayChar() {
		return DEFAULT_DISPLAY_CHAR;
	}

	/**
	 * Method that is called when a unit of time has passed. Reduces the time until turn
	 * condition is satisfied by 1. Drops a SmallFruit if hits successful probability and is current stage.
	 *
	 * @param isCurrentStage a boolean on whether the Sapling is being ticked as an active stage or ticked in the background.
	 * @param location the location of the Tree that the sapling exists at
	 */
	@Override
	public void tick(boolean isCurrentStage, Location location) {
		timeUntilTurn -= 1;

		super.tick(isCurrentStage, location);
	}

	/**
	 * Determines whether the turn condition for transitioning to this stage has been satisfied.
	 *
	 * @return true if the Sapling has been ticked 3 or more times, false otherwise
	 */
	@Override
	public boolean satisfyTurnCondition() {
		return timeUntilTurn <= 0;
	}
}
