package game;

import game.actors.AlienBug;
import game.actors.HumanoidFigure;
import game.actors.HuntsmanSpider;
import game.actors.Player;
import game.creators.ActorCreator;
import game.creators.AlienBugCreator;
import game.creators.HuntsmanSpiderCreator;
import game.creators.ProbabilityCreator;
import game.creators.SuspiciousAstronautCreator;
import game.grounds.*;
import game.items.*;
import game.printers.*;

import game.trees.MaturedInheritree;
import game.trees.Sapling;
import game.trees.Sprout;
import game.trees.TreeLifeCycleManager;
import game.trees.TreeStageFactory;
import game.trees.YoungInheritree;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Woo Jun Jian
 *
 * @version 1.1.0
 */
public class Application {
    /**
     * The main method to start the game.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle() );

        // polymorphia map
        List<String> polymorphia = Arrays.asList(
                        "...~~~~.........~~~...........",
                        "...~~~~.......................",
                        "...~~~........................",
                        "..............................",
                        ".............#####............",
                        ".............#___#...........~",
                        ".............#___#..........~~",
                        ".............##_##.........~~~",
                        ".................~~........~~~",
                        "................~~~~.......~~~",
                        ".............~~~~~~~........~~",
                        "......~.....~~~~~~~~.........~",
                        ".....~~~...~~~~~~~~~..........",
                        ".....~~~~~~~~~~~~~~~~........~",
                        ".....~~~~~~~~~~~~~~~~~~~....~~");
        GameMap gameMap = new GameMap(groundFactory, polymorphia);
        world.addGameMap(gameMap);

        // factory map
        List<String> factory = Arrays.asList(
                ".......",
                ".#####.",
                ".#___#.",
                ".#___#.",
                ".##_##.",
                ".......",
                ".......",
                ".......",
                ".......",
                ".......");
        GameMap factoryMap = new GameMap(groundFactory, factory);
        world.addGameMap(factoryMap);

        // new moon map
        List<String> refactorio = Arrays.asList(
                "..........................~~~~",
                "..........................~~~~",
                "..........................~~~~",
                "~..........................~..",
                "~~...........#####............",
                "~~~..........#___#............",
                "~~~..........#___#............",
                "~~~..........##_##............",
                "~~~..................~~.......",
                "~~~~................~~~~......",
                "~~~~...............~~~~~......",
                "..~................~~~~.......",
                "....................~~........",
                ".............~~...............",
                "............~~~~..............");
        GameMap refactorioMap = new GameMap(groundFactory, refactorio);
        world.addGameMap(refactorioMap);

        // start game message
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        // Adding a particular actor
        gameMap.at(29, 2).addActor(new HuntsmanSpider());

        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));

        // For Testing Purposes
        player.addBalance(50000);

        // Testing REQ4
        // Adding the printable items
        ArrayList<Printer> printerList = new ArrayList<>();
        printerList.add(new EnergyDrinkPrinter(10, 20));
        printerList.add(new DragonSlayerSwordPrinter(100, 50));
        printerList.add(new ToiletRollPrinter(5, 75));
        printerList.add(new TheseusPrinter(100,0));
        printerList.add(new AstleyAIPrinter(50));

        // List of all game maps
        List<GameMap> gameMaps = new ArrayList<>(Arrays.asList(gameMap, factoryMap, refactorioMap));
        // List of map names
        List<String> mapNames = new ArrayList<>(Arrays.asList("Polymorphia", "Factory", "Refactorio"));

        // Adding the computer terminal
        gameMap.at(15, 5).setGround(new ComputerTerminal(printerList, gameMaps, world, mapNames));
        factoryMap.at(3,2).setGround(new ComputerTerminal(printerList, gameMaps, world, mapNames));
        refactorioMap.at(15,5).setGround(new ComputerTerminal(printerList, gameMaps, world, mapNames));

        // Adding LargeBolt and MetalSheet
        LargeBolt largeBolt = new LargeBolt();
        gameMap.at(5, 3).addItem(largeBolt);

        MetalSheet metalSheet = new MetalSheet();
        gameMap.at(4,3).addItem(metalSheet);

        // Adding a Tree with the Inheritree Life-Cycle in Polymorphia
        ArrayList<TreeStageFactory<?>> lifeCycleSequencePolymorphia = new ArrayList<>();
        lifeCycleSequencePolymorphia.add(Sapling.FACTORY);
        lifeCycleSequencePolymorphia.add(MaturedInheritree.FACTORY);

        TreeLifeCycleManager treeALifeCycleManager = new TreeLifeCycleManager(lifeCycleSequencePolymorphia);
        gameMap.at(16,1).setGround(new Tree(treeALifeCycleManager));

        // Adding a Tree with the Inheritree Life-Cycle in Refactorio
        ArrayList<TreeStageFactory<?>> lifeCycleSequenceRefactorio = new ArrayList<>();
        lifeCycleSequenceRefactorio.add(Sprout.FACTORY);
        lifeCycleSequenceRefactorio.add(Sapling.FACTORY);
        lifeCycleSequenceRefactorio.add(YoungInheritree.FACTORY);
        lifeCycleSequenceRefactorio.add(MaturedInheritree.FACTORY);

        TreeLifeCycleManager treeBLifeCycleManager = new TreeLifeCycleManager(lifeCycleSequenceRefactorio);
        refactorioMap.at(24,2).setGround(new Tree(treeBLifeCycleManager));

        // Adding Craters for HuntsmanSpider spawning with non-default spawnRate
        ActorCreator huntsmanFactory = new ProbabilityCreator(new HuntsmanSpiderCreator(), 10);
        gameMap.at(28,1).setGround(new Crater(huntsmanFactory));

        // Adding Craters for SuspiciousAstronaut and AlienBug spawning with default spawnRate
        ActorCreator suspiciousAstronautFactory = new ProbabilityCreator(new SuspiciousAstronautCreator());
        ActorCreator alienBugFactory = new ProbabilityCreator(new AlienBugCreator());
        gameMap.at(29,14).setGround(new Crater(suspiciousAstronautFactory));
        gameMap.at(3,10).setGround(new Crater(alienBugFactory));

        // Adding a MetalPipe
        MetalPipe metalPipe = new MetalPipe();
        gameMap.at(9,9).addItem(metalPipe);

        // Testing REQ2
        AlienBug alienBug = new AlienBug();
//        gameMap.at(15,7).addActor(new AlienBug());
        gameMap.at(1,2).addActor(alienBug);
        gameMap.at(15,8).addItem(new MetalPipe());
        gameMap.at(16,8).addItem(new LargeBolt());
        gameMap.at(15,8).addItem(new MetalSheet());

        // Adding Jar of Pickles
        JarOfPickles jarOfPickles = new JarOfPickles();
        gameMap.at(13,10).addItem(jarOfPickles);
        gameMap.at(12,11).addItem(jarOfPickles);

        //Adding a Pot of Gold
        PotOfGold potofGold = new PotOfGold();
        gameMap.at(3,8).addItem(potofGold);
        gameMap.at(3,7).addItem(new PotOfGold());

        // Testing A3 Requirement 2
        gameMap.at(15, 6).addItem(new ToiletPaperRoll());
        gameMap.at(15, 6).addItem(new MetalPipe());
        gameMap.at(15, 6).addItem(new PotOfGold());
        gameMap.at(15, 6).addItem(new JarOfPickles());
        gameMap.at(15, 6).addItem(new MetalSheet());
        gameMap.at(15, 6).addItem(new LargeBolt());
        gameMap.at(15, 6).addItem(new LargeFruit());
        factoryMap.at(3, 9).addActor(new HumanoidFigure());

        world.run();
    }
}
