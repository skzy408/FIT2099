package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.trees.TreeLifeCycleManager;

/**
 * A class representing a tree on the ground in the game world.
 *
 * @author Woo Jun Jian
 * @version 1.1.0
 */
public class Tree extends Ground {
	/**
	 * The tree life cycle manager which is responsible for managing the life-cycle of stages of this tree.
	 */
	private final TreeLifeCycleManager lifeCycleManager;

	/**
	 * Constructor for a tree with the life-cycle stored in its TreeLifeCycleManager
	 *
	 * @param lifeCycleManager a TreeLifeCycleManager instance that manages the life-cycle of stages of this tree's progression
	 */
	public Tree(TreeLifeCycleManager lifeCycleManager) {
		super(' ');
		this.lifeCycleManager = lifeCycleManager;
	}

	/**
	 * Method that runs when a unit of time has passed. Updates state of the Tree and notifies the Manager of a tick as well.
	 *
	 * @param location the Location of the Tree
	 */
	@Override
	public void tick(Location location) {
		super.tick(location);

		this.lifeCycleManager.updateState(location);
	}

	/**
	 * Get the display char of the current stage of the tree.
	 * @return a char representing the current displayChar of the current stage.
	 */
	@Override
	public char getDisplayChar() {
		return this.lifeCycleManager.getCurrentDisplayChar();
	}
}
