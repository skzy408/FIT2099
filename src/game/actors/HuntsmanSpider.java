package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Status;
import game.actions.AttackAction;
import game.behaviours.AttackBehaviour;
import game.behaviours.WanderBehaviour;

/**
 * A HuntsmanSpider in the game world which is a subclass of Creature
 *
 * @author Woo Jun Jian
 * @version 1.1.0
 */
public class HuntsmanSpider extends Creature {

    /**
     * The default damage of the HuntsmanSpider's IntrinsicWeapon.
     */
    private static final int DEFAULT_INTRINSIC_WEAPON_DAMAGE = 1;

    /**
     * The default verb that describes the use of the HuntsmanSpider's intrinsic weapon.
     */
    private static final String DEFAULT_INTRINSIC_WEAPON_VERB = "kicks";

    /**
     * The default hit rate of HuntsmanSpider's Intrinsic Weapon.
     */
    private static final int DEFAULT_INTRINSIC_WEAPON_HIT_RATE = 25;

    /**
     * Constructor for HuntsmanSpider
     */
    public HuntsmanSpider() {
        super("Huntsman Spider", '8', 1);
        addBehaviour(999, new WanderBehaviour());
        addBehaviour(1, new AttackBehaviour());
        this.addCapability(Status.HOSTILE_TO_INTERN);
    }

    /**
     * Retrieves the customised IntrinsicWeapon of the huntsman spider.
     *
     * @return the IntrinsicWeapon of the huntsman spider
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new IntrinsicWeapon(DEFAULT_INTRINSIC_WEAPON_DAMAGE, DEFAULT_INTRINSIC_WEAPON_VERB, DEFAULT_INTRINSIC_WEAPON_HIT_RATE);
    }

    /**
     * Determines the allowable actions for other actors on the HuntsmanSpider
     *
     * @param otherActor the actor that be performing the action on the HuntsmanSpider
     * @param direction the direction from which the attack is coming
     * @param map the current GameMap
     * @return a list of allowable actions against the HuntsmanSpider
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if(otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }
}
