package game.items;

import edu.monash.fit2099.engine.items.Item;

/**
 * A functional interface responsible for creating instances of Item subclasses
 * @param <I> the class name of a subclass of the Item class
 *
 * @author Woo Jun Jian
 * @version 1.0.0
 */
public interface GenericItemFactory<I extends Item> {

	/**
	 * Instantiates a new instance of the I class and returns it.
	 * @return the new instance of I created
	 */
	public I createInstance();

}
