package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Ability;
import game.Status;

/**
 * A class representing the HumanoidFigure.
 *
 * @author Jessica Taing
 * @version 1.0.0
 */
public class HumanoidFigure extends Actor {

    private static final char DEFAULT_DISPLAY_CHAR = 'H';
    private static final String DEFAULT_NAME = "Humanoid";
    private static final int DEFAULT_STARTING_HIT_POINTS = 1;


    /**
     * Constructor for a HumanoidFigure
     */
    public HumanoidFigure(){
        super(DEFAULT_NAME, DEFAULT_DISPLAY_CHAR, DEFAULT_STARTING_HIT_POINTS);
        this.addCapability(Ability.BUY_SCRAPS);
        this.addCapability(Status.CANNOT_BE_ATTACKED);
    }


    /**
     * At each turn, HumanoidFigure does nothing and sits still.
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return a DoNothingAction instance
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }

}
