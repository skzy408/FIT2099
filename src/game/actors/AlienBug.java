package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.behaviours.FollowBehaviour;
import game.behaviours.PickUpBehaviour;
import game.behaviours.WanderBehaviour;

import java.util.Random;

/**
 * A class representing an AlienBug which is a type of Creature.
 *
 * @author Jessica Taing
 * @version 1.0.0
 */
public class AlienBug extends Creature {
	private final Random rand = new Random();
	private final String name;
	private static final char DEFAULT_DISPLAY_CHAR = 'a';
	private static final String DEFAULT_NAME = "Alien Bug";
	private static final int DEFAULT_STARTING_HIT_POINTS = 2;

	/**
	 * Constructor for AlienBug.
	 */
	public AlienBug() {
		super(DEFAULT_NAME, DEFAULT_DISPLAY_CHAR, DEFAULT_STARTING_HIT_POINTS);
		int random = rand.nextInt(999 - 100 + 1) + 100;
		this.name = "Feature-" + random;
		addBehaviour(1, new PickUpBehaviour());
		addBehaviour(999, new WanderBehaviour());
		this.addCapability(Ability.ENTER_SPACESHIP);
		this.addCapability(Status.HOSTILE_TO_INTERN);
	}

	/**
	 * Method that can be executed when the AlienBug is unconscious due to the action of another actor.
	 * Upon its death, AlienBug drops all items in their inventory.
	 *
	 * @param actor the perpetrator
	 * @param map GameMap where the actor fell unconscious
	 * @return a String describing what happened when the Player is unconscious
	 */
	@Override
	public String unconscious(Actor actor, GameMap map) {
		Location location = map.locationOf(this);
		for (Item item : this.getItemInventory()){
			location.addItem(item);
		}

		super.unconscious(actor, map);
		map.removeActor(this);
		return this + " met their demise at the hand of " + actor;
	}

	/**
	 * At each turn, AlienBug selects a valid action to perform and also checks
	 * if there is an enemy next to it. If so, they will begin following the actor.
	 *
	 * @param actions    collection of possible Actions for this Creature
	 * @param lastAction The Action this Creature took last turn. Can do interesting things in conjunction with Action.getNextAction()
	 * @param map        the GameMap containing the creature
	 * @param display    the I/O object to which messages may be written
	 * @return the valid action that can be performed in that iteration or null if no valid action is found
	 */
	@Override
	public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
		return super.playTurn(actions, lastAction, map, display);
	}

	/**
	 * Determines the allowable actions for other actors on the AlienBug
	 *
	 * @param otherActor the actor that be performing the action on the AlienBug
	 * @param direction the direction from which the attack is coming
	 * @param map the current GameMap
	 * @return a list of allowable actions against the AlienBug
	 */
	@Override
	public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
		ActionList actions = new ActionList();
		if(otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
			actions.add(new AttackAction(this, direction));
		}

		if (checkNearbyActorToFollow(map) != null){
			Actor target = checkNearbyActorToFollow(map);
			beginFollowingBehaviour(target);
		}
		return actions;
	}

	/**
	 * Checks nearby surroundings if there is an actor hostile to the AlienBug.
	 * If valid, returns the subject to be followed or null if otherwise.
	 *
	 * @param map map that contains the AlienBug.
	 * @return subject to be followed.
	 */
	public Actor checkNearbyActorToFollow(GameMap map){
		for (Exit exit : map.locationOf(this).getExits()) {
			Location destination = exit.getDestination();
			if (destination.containsAnActor()) {
				Actor target = destination.getActor();
				if (target.hasCapability(Status.HOSTILE_TO_ENEMY)) {
					return target;
				}
			}
		}
		return null;
	}

	/**
	 * Begins AlienBug's FollowBehaviour on its target.
	 *
	 * @param target actor to be followed.
	 */
	public void beginFollowingBehaviour(Actor target){
		this.addBehaviour(2, new FollowBehaviour(target));
	}

	@Override
	public String toString() {
		return this.name + " (" +
				this.getAttribute(BaseActorAttributes.HEALTH) + "/" +
				this.getAttributeMaximum(BaseActorAttributes.HEALTH) +
				")";
	}
}
