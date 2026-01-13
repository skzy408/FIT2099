package game.creators;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.HuntsmanSpider;

/**
 * A creator that creates instances of HuntsmanSpider actors.
 *
 * @author Woo Jun Jian
 * @version 1.1.1
 */
public class HuntsmanSpiderCreator implements ActorCreator {

    /**
     * Creates a new HuntsmanSpider instance.
     * @return a new HuntsmanSpider instance
     */
    @Override
    public Actor spawnNew(){
        return new HuntsmanSpider();
    }
}
