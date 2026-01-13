package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import game.AttackCapable;
import java.util.Random;

/**
 * An action representing an attack performed by an actor on another actor.
 *
 * @author Woo Jun Jian
 * @version 1.0.1
 */
public class AttackAction extends Action {

    /**
     * The upper bound integer for the hit rate of an intrinsic weapon
     */
    public static final int DEFAULT_INTRINSIC_WEAPON_UPPER_BOUND = 100;

    /**
     * The Actor that is to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack.
     */
    private String direction;

    /**
     * Random number generator
     */
    private Random rand = new Random();

    /**
     * AttackCapable used for the attack.
     */
    private AttackCapable weapon;

    /**
     * Constructor for an AttackAction with a specified target, direction, and weapon.
     *
     * @param target the Actor to attack
     * @param direction the direction where the attack would be performed (only used for display purposes)
     * @param weapon the AttackCapable object representing the weapon used for the attack
     */
    public AttackAction(Actor target, String direction, AttackCapable weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Constructor with intrinsic weapon as default
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only used for display purposes)
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Executes the attack action.
     *
     * @param actor the Actor performing the attack
     * @param map the GameMap where the attack is taking place
     * @return a String describing the result of the attack
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result;
        if (weapon == null) {
            IntrinsicWeapon defaultWeapon = actor.getIntrinsicWeapon();

            if (!(rand.nextInt(DEFAULT_INTRINSIC_WEAPON_UPPER_BOUND) <= defaultWeapon.chanceToHit())) {
                return actor + " misses " + target + ".";
            }

            int damage = defaultWeapon.damage();
            result = actor + " " + defaultWeapon.verb() + " " + target + " for " + damage + " damage.";
            target.hurt(damage);
        } else {
            result = weapon.performAttack(actor, target, map);
        }

        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * A quick description of the attack action to be displayed on menu
     *
     * @param actor the Actor performing the attack
     * @return a String describing the AttackAction
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with " + (weapon != null ? weapon : "Intrinsic Weapon");
    }
}
