package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * A base class representing a generic creature in the game.
 *
 * Created by:
 * @author Woo Jun Jian
 * Modified by:
 * @author Jessica Taing
 * @version 1.1.0
 */
public abstract class Creature extends Actor{
	/**
	 * A map of the creature's behaviours, ordered by the key integer.
	 */
	private Map<Integer, Behaviour> behaviours = new TreeMap<>();

	/**
	 * The constructor of the Creature class.
	 *
	 * @param name        the name of the Creature
	 * @param displayChar the character that will represent the Creature in the display
	 * @param hitPoints   the Creature's starting hit points
	 */
	public Creature(String name, char displayChar, int hitPoints) {
		super(name, displayChar, hitPoints);
	}

	/**
	 * At each turn, select a valid action to perform.
	 *
	 * @param actions    collection of possible Actions for this Creature
	 * @param lastAction The Action this Creature took last turn. Can do interesting things in conjunction with Action.getNextAction()
	 * @param map        the GameMap containing the creature
	 * @param display    the I/O object to which messages may be written
	 * @return the valid action that can be performed in that iteration or null if no valid action is found
	 */
	@Override
	public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
		for (Behaviour behaviour : behaviours.values()) {
			Action action = behaviour.getAction(this, map);
			if(action != null)
				return action;
		}
		return new DoNothingAction();
	}

	/**
	 * Adds a behaviour to the creature's behaviour map with the specified priority.
	 *
	 * @param key the priority of the behaviour
	 * @param behaviour the Behaviour to be added
	 */
	public void addBehaviour(int key, Behaviour behaviour){
		if (!this.behaviours.containsKey(key)){
			behaviours.put(key, behaviour);
		}
	}

	/**
	 * Getter for a Creature's behaviours.
	 *
	 * @return a map representing creature's possible behaviours.
	 */
	public Map<Integer, Behaviour> getBehaviours(){
		return this.behaviours;
	}
}
