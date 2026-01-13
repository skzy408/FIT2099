package game;

/**
 * Enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Woo Jun Jian
 * @author Jessica Taing
 *
 * @version 1.2.0
 */
public enum Status {
    /**
     * Status for actors that are hostile to enemies
     */
    HOSTILE_TO_ENEMY,
    /**
     * Status for actors that are hostile to interns
     */
    HOSTILE_TO_INTERN,
    /**
     * Status for actors that cannot be attacked.
     */
    CANNOT_BE_ATTACKED
}
