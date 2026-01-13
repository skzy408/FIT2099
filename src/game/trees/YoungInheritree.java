package game.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * A class that represents the Young Inheritree stage of a Tree.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class YoungInheritree implements TreeStage{

	/**
	 * The anonymous factory instance of TreeStageFactory functional interface that instantiates a new Young Inheritree.
	 */
	public static final TreeStageFactory<YoungInheritree> FACTORY = YoungInheritree::new;

	/**
	 * An integer used to keep track of ticks remaining until its turn condition is satisfied.
	 */
	private int timeUntilTurn = 6;

	/**
	 * The pre-set display character of a YoungInheritree
	 */
	private static final char DEFAULT_DISPLAY_CHAR = 'y';

	/**
	 * Retrieves the pre-defined display character that represents the YoungInheritree stage
	 * @return the char that represents the YoungInheritree stage
	 */
	@Override
	public char getDisplayChar() {
		return DEFAULT_DISPLAY_CHAR;
	}

	/**
	 * Method that is called when a unit of time has passed. Reduces the time until turn condition is satisfied by 1.
	 *
	 * @param isCurrentStage a boolean on whether the YoungInheritree is being ticked as an active stage or ticked in the background.
	 * @param location the location of the Tree that the YoungInheritree exists at
	 */
	@Override
	public void tick(boolean isCurrentStage, Location location) {
		timeUntilTurn -= 1;
	}

	/**
	 * Determines whether the turn condition for transitioning to this stage has been satisfied.
	 *
	 * @return true if the YoungInheritree has been ticked 6 or more times, false otherwise
	 */
	@Override
	public boolean satisfyTurnCondition() {
		return timeUntilTurn <= 0;
	}
}
