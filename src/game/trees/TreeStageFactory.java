package game.trees;

/**
 * A functional interface responsible for creating instances of TreeStage concrete classes
 * @param <T> the class name of a TreeStage concrete class
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public interface TreeStageFactory<T extends TreeStage> {

	/**
	 * Creates an instance of T class.
	 * @return a new instance of T class
	 */
	public T createTreeStageInstance();
}
