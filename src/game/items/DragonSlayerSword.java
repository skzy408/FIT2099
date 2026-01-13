package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.AttackCapable;
import game.actions.AttackAction;

import java.util.Random;

/**
 * A class that represents the Dragon Slayer Sword Weapon.
 *
 * @author Yee Zi Le
 * @version 1.0.0
 */
public class DragonSlayerSword extends WeaponItem implements AttackCapable {

    /**
     * A random number generator.
     */
    private final Random rand = new Random();

    /**
     * Constructor for this class that provides the default values for the WeaponItem.
     */
    public DragonSlayerSword() {
        super("Dragon Slayer Replica", 'x', 50, "whacks", 75);
    }

    /**
     * Performs an attack action using the dragon slayer sword against the target.
     *
     * @param actor  the actor performing the attack
     * @param target the target actor being attacked
     * @param map    the GameMap where the attack is taking place
     * @return a String describing the result of the attack
     */
    @Override
    public String performAttack(Actor actor, Actor target, GameMap map) {
        if (!(rand.nextInt(100) <= chanceToHit())) {
            return actor + " misses " + target + ".";
        }

        int damage = damage();
        String result = actor + " " + verb() + " " + target + " for " + damage + " damage.";
        target.hurt(damage);

        return result;
    }

    /**
     * List of allowable actions that the item allows its owner to do to other actor. Allows Actor to Attack the other actor.
     *
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return an unmodifiable list of an AttackAction
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location){
        ActionList actions = new ActionList();
        actions.add(new AttackAction(otherActor, location.toString(), this));
        return actions;
    }
}
