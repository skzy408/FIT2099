package game.trees;

import edu.monash.fit2099.engine.positions.Location;
import java.util.ArrayList;

/**
 * A class that manages the life cycle of at tree by managing a sequence of tree stages.
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public class TreeLifeCycleManager {

	/**
	 * The list of factories in sequence that instantiates its corresponding tree stage.
	 */
	private final ArrayList<TreeStageFactory<?>> treeStageFactories;

	/**
	 * The list of tree stages representing the different stages of growth for the tree.
	 */
	private ArrayList<TreeStage> treeStages;

	/**
	 * The index of the current tree stage.
	 */
	private int currentStageIdx = 0;

	/**
	 * Constructor for a TreeLifeCycleManager object.
	 * @param treeStageFactories a list of TreeStageFactory objects where index 0 is the starting Tree
	 *                            Stage and each consecutive TreeStageFactory is the proceeding Tree
	 *                            Stage in the life cycle. (Must have one or more elements)
	 */
	public TreeLifeCycleManager(ArrayList<TreeStageFactory<?>> treeStageFactories){
		this.treeStageFactories = treeStageFactories;
		this.treeStages = new ArrayList<>();

		if (treeStageFactories.isEmpty()){
			throw new IllegalArgumentException("Life cycle arraylist must contain at least one TreeStageFactory.");
		}
		this.addToStageList(treeStageFactories.get(currentStageIdx).createTreeStageInstance());

		// Add next TreeStage if exists
		if (treeStageFactories.size() >= 2) {
			this.addToStageList(treeStageFactories.get(currentStageIdx + 1).createTreeStageInstance());
		}
	}

	/**
	 * Method that represents a unit of time passing. Notifies the current stage and the next stage(if exists)
	 * of the passing of time. Moves onto the next stage if its condition is satisfied and adds the proceeding
	 * stage onto the treeStage list.
	 * @param location the location at which the Tree exists at
	 */
	public void updateState(Location location){
    // Tick active stage
		this.treeStages.get(currentStageIdx).tick(true, location);

		if (isNotLastStage(currentStageIdx)){
      // Tick the non-active stage in background
			TreeStage nextStage = this.treeStages.get(currentStageIdx+1);
			nextStage.tick(false, location);

			// Move onto the next stage
			if (nextStage.satisfyTurnCondition()){
				currentStageIdx++;

				// Add proceeding stage in the background if not last stage
				if (isNotLastStage(currentStageIdx)) {
					this.addToStageList(treeStageFactories.get(currentStageIdx + 1).createTreeStageInstance());
				}
			}
		}
	}

	/**
	 * Gets the display char of the current tree stage.
	 * @return the char representing the display char of the current tree stage
	 */
	public char getCurrentDisplayChar(){
		return this.treeStages.get(currentStageIdx).getDisplayChar();
	}

	/**
	 * Checks whether the input index is the last stage in the life-cycle.
	 * @param idx an integer representing an index number.
	 * @return true if the index is not the last stage, false otherwise.
	 */
	private boolean isNotLastStage(int idx){
		return idx < (treeStageFactories.size() - 1);
	}

	/**
	 * Adds the input treeStage into the treeStages instance variable.
	 * @param treeStage the TreeStage to add into the arraylist of treeStages
	 */
	private void addToStageList(TreeStage treeStage){
		this.treeStages.add(treeStage);
	}
}
