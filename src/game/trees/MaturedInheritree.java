package game.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.items.LargeFruit;

/**
 * A class that represents the matured stage of the Inheritree.
 *
 * @author Woo Jun Jian
 * @version 1.1.0
 */
public class MaturedInheritree extends FruitBearingTreeStage {

	/**
	 * The anonymous factory instance of TreeStageFactory functional interface that instantiates a new MaturedInheritree.
	 */
	public static final TreeStageFactory<MaturedInheritree> FACTORY = MaturedInheritree::new;

	/**
	 * An integer used to keep track of ticks remaining until its turn condition is satisfied
	 */
	private int timeUntilTurn = 5;

	/**
	 * The default integer drop rate of LargeFruit from a MaturedInheritree stage out of 100
	 */
	private static final int FRUIT_DROP_RATE = 20;

	/**
	 * The pre-set display character of a MaturedInheritree
	 */
	private static final char DEFAULT_DISPLAY_CHAR = 'T';

	/**
	 * Constructor for a Matured Inheritree stage.
	 */
	public MaturedInheritree(){
		super(FRUIT_DROP_RATE, LargeFruit.FACTORY);
	}

	/**
	 * Retrieves the pre-defined display character for MaturedInheritree
	 *
	 * @return the Char that represents a MaturedInheritree
	 */
	@Override
	public char getDisplayChar() {
		return DEFAULT_DISPLAY_CHAR;
	}

	/**
	 * Method that is called when a unit of time has passed. Reduces the time until turn
	 * condition is satisfied by 1. Drops a LargeFruit if hits successful probability and is the current stage.
	 *
	 * @param isCurrentStage a boolean on whether the MaturedInheritree is being ticked as an active stage or being ticked in the background.
	 * @param location the location of the Tree that the MaturedInheritree exists at
	 */
	@Override
	public void tick(boolean isCurrentStage,Location location) {
		timeUntilTurn -= 1;

		super.tick(isCurrentStage, location);
	}

	/**
	 * Determines whether the turn condition for transitioning to this stage has been satisfied
	 *
	 * @return true if the MaturedInheritree has been ticked 5 or more times, false otherwise
	 */
	@Override
	public boolean satisfyTurnCondition(){
		return timeUntilTurn <= 0;
	}
}
