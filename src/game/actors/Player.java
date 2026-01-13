package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Ability;
import game.FancyMessage;
import game.Status;

/**
 * Class representing the Player(Intern).
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Woo Jun Jian
 *
 * @version 1.1.1
 */
public class Player extends Actor {
    /**
     * The damage of the player's IntrinsicWeapon.
     */
    private static final int DEFAULT_INTRINSIC_WEAPON_DAMAGE = 1;

    /**
     * The verb that describes the use of the player's intrinsic weapon.
     */
    private static final String DEFAULT_INTRINSIC_WEAPON_VERB = "demolishes";

    /**
     * The hit rate of the player's intrinsic weapon.
     */
    private static final int DEFAULT_INTRINSIC_WEAPON_HIT_RATE = 5;

    /**
     * Constructor for the Player class.
     *
     * @param name the name to call the player in the UI
     * @param displayChar the character to represent the player in the GameMap display
     * @param hitPoints the player's starting number of hit points
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.ENTER_SPACESHIP);
        this.addCapability(Ability.HAS_CREDIT);
    }

    /**
     * Handles the player's turn by displaying a menu of available actions.
     *
     * @param actions the ActionList of possible actions for the Player to take
     * @param lastAction the Action taken by Player last turn
     * @param map the GameMap containing the Player
     * @param display the Display object that manages the I/O
     * @return the Action selected by the player for this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (!this.isConscious()){
            this.unconscious(map);
            return new DoNothingAction();
        }

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        System.out.printf("%s\nHP: %d/%d\n",this.name, getAttribute(BaseActorAttributes.HEALTH), getAttributeMaximum(BaseActorAttributes.HEALTH));
        System.out.println("Balance: " + this.getBalance());
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Method that can be executed when the Player is unconscious due to the action of another actor
     *
     * @param actor the perpetrator
     * @param map GameMap where the actor fell unconscious
     * @return a String describing what happened when the Player is unconscious
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        super.unconscious(actor, map);
        return FancyMessage.YOU_ARE_FIRED;
    }

    /**
     * Method that can be executed to return the message when the Player becomes unconscious.
     *
     * @param map the GameMap containing the player
     * @return the String message indicating what happened to the Player
     */
    @Override
    public String unconscious(GameMap map) {
        super.unconscious(map);
        return FancyMessage.YOU_ARE_FIRED;
    }

    /**
     * Returns the custom IntrinsicWeapon of the player
     *
     * @return the IntrinsicWeapon of the player
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new IntrinsicWeapon(DEFAULT_INTRINSIC_WEAPON_DAMAGE, DEFAULT_INTRINSIC_WEAPON_VERB,
            DEFAULT_INTRINSIC_WEAPON_HIT_RATE);
    }

}
