package game.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that represents a stage in the life cycle of a tree.
 *
 * @author Woo Jun Jian
 * @version 1.1.0
 */
public interface TreeStage {
	/**
	 * Retrieves the display character representing the stage.
	 * @return the Char that represents the stage
	 */
	char getDisplayChar();

	/**
	 * Method that is called when a unit of time has passed. This is where interaction with the surrounding and internal clocks can be implemented.
	 * @param isCurrentStage a boolean specifying whether the TreeStage is being ticked as an active stage or ticked in the background.
	 * @param location the location of the Tree that this TreeStage exists at
	 */
	void tick(boolean isCurrentStage, Location location);

	/**
	 * Determines whether the specified TreeStage has the ability to be transitioned into and whether it
	 * satisfies the turn condition for transitioning to this stage.
	 *
	 * @return true if the tree stage's turn condition has been satisfied, false otherwise or if the tree stage cannot be turned into.
	 */
	boolean satisfyTurnCondition();
}
