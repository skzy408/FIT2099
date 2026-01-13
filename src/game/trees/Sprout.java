package game.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * A class that represents the Sprout Stage of a Tree.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class Sprout implements TreeStage{

	/**
	 * The anonymous factory instance of TreeStageFactory functional interface that instantiates a new Sprout.
	 */
	public static final TreeStageFactory<Sprout> FACTORY = Sprout::new;

	/**
	 * The pre-set display character of a Sprout
	 */
	private static final char DEFAULT_DISPLAY_CHAR = ',';

	/**
	 * Retrieves the pre-defined display character that represents the Sprout stage.
	 * @return the Char that represents the Sprout stage
	 */
	@Override
	public char getDisplayChar() {
		return DEFAULT_DISPLAY_CHAR;
	}

	/**
	 * Method that is called when a unit of time has passed. Time passes for the Sprout but it does not do anything as it is dormant.
	 * @param isCurrentStage a boolean specifying whether the TreeStage is being ticked as an active stage or ticked in the background.
	 * @param location the location of the Tree that this TreeStage belongs to.
	 */
	@Override
	public void tick(boolean isCurrentStage, Location location) {
	}

	/**
	 * Determines whether the turn condition for transitioning to this stage has been satisfied.
	 * @return always returns false as its turn condition will never be satisfied.
	 */
	@Override
	public boolean satisfyTurnCondition() {
		return false;
	}
}
