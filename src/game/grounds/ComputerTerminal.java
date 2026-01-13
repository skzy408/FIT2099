package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;

import game.Ability;
import game.actions.PrintAction;
import game.actions.TravelAction;
import game.printers.Printer;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the computer terminal in the spaceship that the intern can print items from.
 * The terminal provides options for actors to print items using available printers and to travel
 * between different game maps.
 *
 * @author Yee Zi Le
 * @author Samantha Khoo
 * @version 1.0.1
 */
public class ComputerTerminal extends Ground {

    /**
     * The list of printers stored in the computer terminal,
     * representing the list of items that the actor can print
     * from the computer terminal.
     */
    private ArrayList<Printer> printerList;
    /**
     * The current World the computer terminal is in
     */
    private World world;
    /**
     * All game maps that can be travelled to from the current map
     */
    private List<GameMap> travellableGameMaps;
    /**
     * All names of the game maps that are in the current world
     */
    private List<String> mapNames;

    /**
     * Constructor for the ComputerTerminal.
     *
     * @param printerList the list of printers stored that represents the list of items that can be printed
     * @param gameMaps the list of game maps that can be travelled to
     * @param world the current world
     * @param mapNames the names of the game maps in the current world
     */
    public ComputerTerminal(ArrayList<Printer> printerList, List<GameMap> gameMaps, World world, List<String> mapNames) {
        super('=');
        this.printerList = printerList;
        this.travellableGameMaps = gameMaps;
        this.world = world;
        this.mapNames = mapNames;
    }

    /**
     * Returns a list of actions available when the computer terminal is at one of the actor's exits.
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return an ActionList containing the allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        if (actor.hasCapability(Ability.HAS_CREDIT)) {
            for (Printer printer : printerList) {
                actions.add(new PrintAction(printer));
            }
        }

        GameMap currentMap = location.map();
        for (int i = 0; i < travellableGameMaps.size(); i++) {
            GameMap map = travellableGameMaps.get(i);
            if (map != currentMap) {
                actions.add(new TravelAction(map, world, mapNames.get(i)));  // Pass the map name here
            }
        }

        return actions;
    }

    /**
     * Methods that determine can the actor enter the computer terminal ground
     * @param actor the Actor to check
     * @return false always to not allow any actor to enter the ground
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
