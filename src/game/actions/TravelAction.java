package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;

/**
 * This class represents the action of travelling between different game maps in a world.
 *
 * @author Samantha Khoo
 * @version 1.0.0
 */
public class TravelAction extends Action {
    /**
     * Game map that the player is travelling to
     */
    private GameMap destinationMap;
    /**
     * Current world that the player is in
     */
    private World world;
    /**
     * Name of game map destination
     */
    private String mapName;

    /**
     * Constructor for the TravelAction.
     *
     * @param destinationMap The map to which the actor will travel
     * @param world The world containing the maps
     * @param mapName The name of the destination map
     */
    public TravelAction(GameMap destinationMap, World world, String mapName) {
        this.destinationMap = destinationMap;
        this.world = world;
        this.mapName = mapName;
    }

    /**
     * Finds a suitable spawn location for the actor on the destination map.
     *
     * @param map The destination map
     * @param actor The actor to be placed on the map
     * @return A suitable spawn location, or a default location if none are available
     */
    public Location findSpawnLocation(GameMap map, Actor actor) {
        for (int x = 0; x < map.getXRange().max(); x++) {
            for (int y = 0; y < map.getYRange().max(); y++) {
                Location location = map.at(x, y);
                if (location.getGround() != null && location.getGround().getDisplayChar() == '_') {
                    if (location.canActorEnter(actor) && !location.containsAnActor()) {
                        return location;
                    }
                }
            }
        }
        return new Location(map, 0, 0); // default spawn point, if spaceship is full
    }

    /**
     * Executes the travel action, moving the actor from the current map to the destination map.
     *
     * @param actor The actor performing the action
     * @param map The current map
     * @return A string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        map.removeActor(actor);
        Location spawnLocation = findSpawnLocation(destinationMap, actor);
        world.addPlayer(actor, spawnLocation);
        return actor + " has travelled to " + this.mapName;
    }

    /**
     * Returns a description of the travel action for display in the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action in the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " travels to " + mapName;
    }
}
